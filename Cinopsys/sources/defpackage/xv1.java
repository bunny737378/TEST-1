package defpackage;

import j$.time.DayOfWeek;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.format.TextStyle;
import j$.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class xv1 extends vv1 {
    public static final ZoneId e = ZoneId.of("UTC");
    public final int c;
    public final ArrayList d;

    public xv1(Locale locale) {
        super(locale);
        this.c = WeekFields.of(locale).getFirstDayOfWeek().getValue();
        ws4 ws4Var = wv1.a;
        ArrayList arrayList = new ArrayList(ws4Var.b());
        int iB = ws4Var.b();
        for (int i = 0; i < iB; i++) {
            DayOfWeek dayOfWeek = (DayOfWeek) ws4Var.get(i);
            arrayList.add(new k3b(dayOfWeek.getDisplayName(TextStyle.FULL_STANDALONE, locale), dayOfWeek.getDisplayName(TextStyle.NARROW_STANDALONE, locale)));
        }
        this.d = arrayList;
    }

    @Override // defpackage.vv1
    public final int d() {
        return this.c;
    }

    @Override // defpackage.vv1
    public final zv1 e(int i, int i2) {
        return l(LocalDate.of(i, i2, 1));
    }

    @Override // defpackage.vv1
    public final zv1 f(long j) {
        return l(Instant.ofEpochMilli(j).atZone(e).withDayOfMonth(1).m());
    }

    @Override // defpackage.vv1
    public final zv1 g(dv1 dv1Var) {
        return l(LocalDate.of(dv1Var.q, dv1Var.t, 1));
    }

    @Override // defpackage.vv1
    public final List i() {
        return this.d;
    }

    @Override // defpackage.vv1
    public final zv1 k(zv1 zv1Var, int i) {
        return i <= 0 ? zv1Var : l(Instant.ofEpochMilli(zv1Var.e).atZone(e).m().plusMonths(i));
    }

    public final zv1 l(LocalDate localDate) {
        int value = localDate.getDayOfWeek().getValue() - this.c;
        if (value < 0) {
            value += 7;
        }
        return new zv1(localDate.getYear(), localDate.getMonthValue(), localDate.lengthOfMonth(), value, localDate.K(LocalTime.MIDNIGHT).G(e).toInstant().toEpochMilli());
    }

    public final String toString() {
        return "CalendarModel";
    }
}
