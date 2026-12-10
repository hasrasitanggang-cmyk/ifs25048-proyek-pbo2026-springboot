package org.delcom.ifs25048springboottravelplanner.framework.view;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.*;
import org.delcom.ifs25048springboottravelplanner.adapter.presenter.*;
import org.delcom.ifs25048springboottravelplanner.domain.entity.*;
import org.delcom.ifs25048springboottravelplanner.domain.exception.DomainException;
import org.delcom.ifs25048springboottravelplanner.framework.auth.AuthSession;
import org.delcom.ifs25048springboottravelplanner.usecase.TripUseCase;
import java.util.List;

@Route(value = "budget", layout = MainLayout.class)
@PageTitle("Budget studio | Green Explorer")
@JsModule("./green-explorer-workspace-v7.js")
@StyleSheet("context://green-explorer-motion-v3.css")
public class BudgetView extends VerticalLayout implements BeforeEnterObserver {
    private final transient AuthSession auth;
    private final transient TripUseCase trips;
    private final transient TripPresenter presenter;
    private final Div stats = new Div();
    private final Div chart = new Div();
    private final Grid<Trip> table = new Grid<>(Trip.class, false);
    private final ComboBox<TravelStyleFilter> filter = new ComboBox<>("Travel style");
    private final Span count = new Span();
    private boolean ready;

    public BudgetView(AuthSession auth, TripUseCase trips, TripPresenter presenter) {
        this.auth = auth; this.trips = trips; this.presenter = presenter;
        SharedViewUi.prepareWorkspace(this);
        Div hero = SharedViewUi.workspaceHero("YOUR WORKSPACE / BUDGET STUDIO",
                "Make every rupiah count.",
                "Explore your estimated travel budgets. These are planning estimates, not actual expenses or live prices.");
        filter.setItems(TravelStyleFilter.values()); filter.setItemLabelGenerator(TravelStyleFilter::getLabel);
        filter.setValue(TravelStyleFilter.ALL); filter.setWidthFull();
        filter.addValueChangeListener(e -> refresh());
        Button reload = new Button("Refresh", e -> refresh());
        Div controls = new Div(filter, reload); controls.addClassName("ge-budget-controls");
        stats.addClassName("ge-stat-grid");
        chart.addClassName("ge-admin-panel");
        table.addColumn(Trip::destination).setHeader("Destination").setSortable(true).setAutoWidth(true);
        table.addColumn(t -> presenter.formatStyle(t.style())).setHeader("Style").setAutoWidth(true);
        table.addColumn(presenter::formatDuration).setHeader("Duration").setAutoWidth(true);
        table.addColumn(t -> presenter.formatBudget(t.estimatedBudget())).setHeader("Estimated budget").setComparator(Trip::estimatedBudget).setAutoWidth(true);
        table.addColumn(t -> presenter.formatBudget(BudgetPresenter.dailyBudget(t))).setHeader("Average / day").setAutoWidth(true);
        table.setWidthFull(); table.setAllRowsVisible(true);
        count.addClassName("ge-muted-text");
        Div detail = new Div(new H3("Budget by journey"), count, table); detail.addClassName("ge-admin-panel");
        addClassNames("ge7-workspace", "ge7-budget");
        hero.getElement().appendChild(new Element("ge7-budget-widget"));
        add(hero, controls, stats, chart, detail);
    }
    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        SharedViewUi.enterWorkspace(event, auth, () -> {
            ready = true;
            refresh();
        });
    }
    private void refresh() {
        if (!ready) return;
        try {
            List<Trip> own = trips.list(auth.requireUserId(), "", filter.getValue(), TripSortOption.BUDGET_DESC);
            BudgetPresenter.Summary summary = BudgetPresenter.summarize(own);
            stats.removeAll();
            stats.add(stat("TOTAL ESTIMATED BUDGET", presenter.formatBudget(summary.total())),
                stat("JOURNEYS", String.valueOf(summary.count())),
                stat("AVERAGE / JOURNEY", presenter.formatBudget(summary.average())));
            chart.removeAll(); chart.add(new H3("Budget by travel style"));
            if (summary.total().signum() == 0) chart.add(new Paragraph("No positive estimated budget in this selection."));
            for (BudgetPresenter.StyleBudget row : summary.styles()) {
                String pct = row.percent().stripTrailingZeros().toPlainString() + "%";
                Div caption = new Div(new Span(presenter.formatStyle(row.style()) + " / " + row.count() + " journeys"), new Span(presenter.formatBudget(row.amount()) + " / " + pct));
                caption.addClassName("ge-budget-label");
                Div fill = new Div(); fill.addClassNames("ge-budget-fill", "ge-budget-" + row.style().name().toLowerCase(java.util.Locale.ROOT));
                fill.getStyle().set("width", pct);
                Div track = new Div(fill); track.addClassName("ge-budget-track");
                track.getElement().setAttribute("role", "img"); track.getElement().setAttribute("aria-label", presenter.formatStyle(row.style()) + " " + pct);
                chart.add(caption, track);
            }
            table.setItems(own); count.setText(own.size() + " journeys shown");
        } catch (DomainException e) {
            stats.removeAll(); chart.removeAll(); table.setItems(List.of()); count.setText("");
            Notification.show("Unable to load budget. Please sign in again."); UI.getCurrent().navigate(LoginView.class);
        }
    }
    private Div stat(String label, String value) {
        Span title = new Span(label); title.addClassName("ge-stat-label");
        H3 amount = new H3(value); amount.addClassName("ge-stat-value");
        Div card = new Div(title, amount); card.addClassName("ge-stat"); return card;
    }
}
