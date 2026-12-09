package defpackage;

import android.icu.text.DisplayContext;
import android.icu.text.RelativeDateTimeFormatter;
import android.icu.util.ULocale;
import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.format.DateTimeFormatter;
import j$.time.format.FormatStyle;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class hu {
    public static final hu a = new hu();
    public static volatile Locale b;
    public static final DateTimeFormatter c;
    public static volatile Locale d;

    static {
        Locale locale = Locale.getDefault();
        locale.getClass();
        b = locale;
        DateTimeFormatter dateTimeFormatterOfLocalizedTime = DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT);
        dateTimeFormatterOfLocalizedTime.getClass();
        c = dateTimeFormatterOfLocalizedTime;
    }

    public static String a(o37 o37Var, String str) {
        o37Var.getClass();
        Locale locale = b;
        locale.getClass();
        Instant instantOfEpochMilli = Instant.ofEpochMilli(o37Var.e());
        instantOfEpochMilli.getClass();
        String str2 = instantOfEpochMilli.atZone(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern(str, locale));
        str2.getClass();
        return str2;
    }

    public static String b(long j, p2d p2dVar, boolean z) {
        RelativeDateTimeFormatter.RelativeUnit relativeUnit;
        p2dVar.getClass();
        RelativeDateTimeFormatter.Direction direction = z ? RelativeDateTimeFormatter.Direction.LAST : RelativeDateTimeFormatter.Direction.NEXT;
        RelativeDateTimeFormatter relativeDateTimeFormatter = RelativeDateTimeFormatter.getInstance(ULocale.forLocale(b), null, RelativeDateTimeFormatter.Style.SHORT, DisplayContext.CAPITALIZATION_NONE);
        double d2 = j;
        switch (p2dVar.ordinal()) {
            case 0:
                relativeUnit = RelativeDateTimeFormatter.RelativeUnit.SECONDS;
                break;
            case 1:
                relativeUnit = RelativeDateTimeFormatter.RelativeUnit.MINUTES;
                break;
            case 2:
                relativeUnit = RelativeDateTimeFormatter.RelativeUnit.HOURS;
                break;
            case 3:
                relativeUnit = RelativeDateTimeFormatter.RelativeUnit.DAYS;
                break;
            case 4:
                relativeUnit = RelativeDateTimeFormatter.RelativeUnit.WEEKS;
                break;
            case 5:
                relativeUnit = RelativeDateTimeFormatter.RelativeUnit.MONTHS;
                break;
            case 6:
                relativeUnit = RelativeDateTimeFormatter.RelativeUnit.YEARS;
                break;
            default:
                qp3.c();
                return null;
        }
        String str = relativeDateTimeFormatter.format(d2, direction, relativeUnit);
        str.getClass();
        return str;
    }

    public static Locale c() {
        Locale locale = b;
        Locale locale2 = d;
        locale.getClass();
        String country = locale.getCountry();
        country.getClass();
        return (country.length() == 0 && locale2 != null && e77.i(locale2.getLanguage(), locale.getLanguage())) ? locale2 : locale;
    }
}
