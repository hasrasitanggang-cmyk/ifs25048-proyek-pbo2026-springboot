package org.delcom.ifs25048springboottravelplanner.config;
import org.delcom.ifs25048springboottravelplanner.domain.repository.IUserRepository;
import org.delcom.ifs25048springboottravelplanner.usecase.AuthUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.boot.DefaultApplicationArguments;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RootAdminBlankCoverageTest {
    @Test void blankInitialPasswordRejectedBeforeSeeding() throws Exception {
        var users=mock(IUserRepository.class); var auth=mock(AuthUseCase.class);
        when(users.findByUsername("admin")).thenReturn(Optional.empty());
        var runner=new AppConfig().rootAdminInitializer(auth,users, mock(org.delcom.ifs25048springboottravelplanner.usecase.TripUseCase.class), java.time.Clock.systemUTC(), " ADMIN ","   ");
        var args = new DefaultApplicationArguments(new String[0]);
        var error = assertThrows(IllegalStateException.class, () -> runner.run(args));
        assertTrue(error.getMessage().contains("ROOT_PASSWORD"));
        verifyNoInteractions(auth);
    }
}
