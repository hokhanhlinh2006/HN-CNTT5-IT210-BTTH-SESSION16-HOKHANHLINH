package example.btth16.Service;
import example.btth16.entity.Wallet;
import example.btth16.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;
import java.math.BigDecimal;

@Service
public class WalletService {

    private WalletRepository walletRepository;
    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {

        Wallet from = walletRepository.findById(fromWalletId);

    }
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("LOG: " + message);
    }
}