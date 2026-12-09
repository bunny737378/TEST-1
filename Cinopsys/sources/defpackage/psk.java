package defpackage;

import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class psk extends x5l {
    public long u;
    public String v;

    @Override // defpackage.x5l
    public final boolean a0() {
        Calendar calendar = Calendar.getInstance();
        this.u = ((long) (calendar.get(16) + calendar.get(15))) / 60000;
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        StringBuilder sb = new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length());
        sb.append(lowerCase);
        sb.append('-');
        sb.append(lowerCase2);
        this.v = sb.toString();
        return false;
    }

    public final long d0() {
        b0();
        return this.u;
    }

    public final String e0() {
        b0();
        return this.v;
    }
}
