package defpackage;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneOffset;
import j$.time.chrono.Chronology;
import j$.time.format.DateTimeFormatterBuilder;
import j$.time.format.DateTimeParseException;
import j$.time.format.FormatStyle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class vv1 {
    public final Locale a;
    public final LinkedHashMap b = new LinkedHashMap();

    public vv1(Locale locale) {
        this.a = locale;
    }

    public String a(long j, String str, Locale locale) {
        return Instant.ofEpochMilli(j).atZone(xv1.e).m().format(hoe.K(str, locale, this.b));
    }

    public dv1 b(long j) {
        LocalDate localDateM = Instant.ofEpochMilli(j).atZone(xv1.e).m();
        return new dv1(localDateM.getYear(), localDateM.getMonthValue(), localDateM.getDayOfMonth(), 1000 * localDateM.atStartOfDay().toEpochSecond(ZoneOffset.UTC));
    }

    public qq3 c(Locale locale) {
        return rpe.I(DateTimeFormatterBuilder.getLocalizedDateTimePattern(FormatStyle.SHORT, null, Chronology.ofLocale(locale), locale));
    }

    public abstract int d();

    public abstract zv1 e(int i, int i2);

    public abstract zv1 f(long j);

    public abstract zv1 g(dv1 dv1Var);

    public dv1 h() {
        LocalDate localDateNow = LocalDate.now();
        return new dv1(localDateNow.getYear(), localDateNow.getMonthValue(), localDateNow.getDayOfMonth(), localDateNow.K(LocalTime.MIDNIGHT).G(xv1.e).toInstant().toEpochMilli());
    }

    public abstract List i();

    public dv1 j(String str, String str2, Locale locale) {
        try {
            LocalDate localDate = LocalDate.parse(str, hoe.K(str2, locale, this.b));
            return new dv1(localDate.getYear(), localDate.getMonth().getValue(), localDate.getDayOfMonth(), localDate.K(LocalTime.MIDNIGHT).G(xv1.e).toInstant().toEpochMilli());
        } catch (DateTimeParseException unused) {
            return null;
        }
    }

    public abstract zv1 k(zv1 zv1Var, int i);
}
