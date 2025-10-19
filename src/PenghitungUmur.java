import com.toedter.calendar.JDateChooser;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.text.SimpleDateFormat;
import java.util.Date;


public class PenghitungUmur {
    private LocalDate tanggalLahir;

    // Constructor
    public PenghitungUmur(LocalDate tanggalLahir) {
        this.tanggalLahir = tanggalLahir;
    }

    // Mutator
    public void setTanggalLahir(LocalDate tanggalLahir) {
        this.tanggalLahir = tanggalLahir;
    }

    // Accessor
    public LocalDate getTanggalLahir() {
        return tanggalLahir;
    }

    // Hitung umur
    public Period hitungUmur() {
        LocalDate sekarang = LocalDate.now();
        return Period.between(tanggalLahir, sekarang);
    }

    // Hitung tanggal ulang tahun berikutnya
    public LocalDate ulangTahunBerikutnya() {
        LocalDate sekarang = LocalDate.now();
        LocalDate nextBirthday = tanggalLahir.withYear(sekarang.getYear());
        if (nextBirthday.isBefore(sekarang) || nextBirthday.isEqual(sekarang)) {
            nextBirthday = nextBirthday.plusYears(1);
        }
        return nextBirthday;
    }
}
