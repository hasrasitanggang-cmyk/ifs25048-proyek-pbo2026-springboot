// Preserve the connection indicator and the existing Vaadin navbar layout.
const markConnection = (indicator) => {
  if (!indicator.hasAttribute('role')) {
    indicator.setAttribute('role', 'region');
    indicator.setAttribute('aria-label', 'Connection status');
  }
};

const markNavbar = async (layout) => {
  await customElements.whenDefined('vaadin-app-layout');
  await layout.updateComplete;
  const navbar = layout.shadowRoot?.querySelector('[part~="navbar-top"]');
  if (navbar && !navbar.hasAttribute('role')) {
    navbar.setAttribute('role', 'banner');
  }
};

const selector = 'vaadin-connection-indicator, vaadin-app-layout.ge-app-layout';
const mark = (element) => {
  if (element.matches('vaadin-connection-indicator')) {
    markConnection(element);
  } else {
    void markNavbar(element);
  }
};
const scan = (root) => {
  if (root.nodeType === Node.ELEMENT_NODE && root.matches(selector)) {
    mark(root);
  }
  root.querySelectorAll?.(selector).forEach(mark);
};
const observer = new MutationObserver((records) => {
  for (const record of records) {
    for (const node of record.addedNodes) {
      if (node.nodeType === Node.ELEMENT_NODE) {
        scan(node);
      }
    }
  }
});
observer.observe(document.documentElement, { childList: true, subtree: true });
scan(document);
