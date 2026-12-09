package defpackage;

import j$.time.DateTimeException;
import j$.time.ZoneOffset;

/* JADX INFO: loaded from: classes3.dex */
public final class vy6 implements xui, sa3 {
    public Boolean a;
    public Integer b;
    public Integer c;
    public Integer d;

    public vy6(Boolean bool, Integer num, Integer num2, Integer num3) {
        this.a = bool;
        this.b = num;
        this.c = num2;
        this.d = num3;
    }

    @Override // defpackage.xui
    public final Boolean E() {
        return this.a;
    }

    @Override // defpackage.sa3
    public final Object a() {
        return new vy6(this.a, this.b, this.c, this.d);
    }

    public final wui b() {
        int i = e77.i(this.a, Boolean.TRUE) ? -1 : 1;
        Integer num = this.b;
        Integer numValueOf = num != null ? Integer.valueOf(num.intValue() * i) : null;
        Integer num2 = this.c;
        Integer numValueOf2 = num2 != null ? Integer.valueOf(num2.intValue() * i) : null;
        Integer num3 = this.d;
        Integer numValueOf3 = num3 != null ? Integer.valueOf(num3.intValue() * i) : null;
        cvg cvgVar = dvi.a;
        try {
            if (numValueOf != null) {
                ZoneOffset zoneOffsetOfHoursMinutesSeconds = ZoneOffset.ofHoursMinutesSeconds(numValueOf.intValue(), numValueOf2 != null ? numValueOf2.intValue() : 0, numValueOf3 != null ? numValueOf3.intValue() : 0);
                zoneOffsetOfHoursMinutesSeconds.getClass();
                return new wui(zoneOffsetOfHoursMinutesSeconds);
            }
            if (numValueOf2 != null) {
                ZoneOffset zoneOffsetOfHoursMinutesSeconds2 = ZoneOffset.ofHoursMinutesSeconds(numValueOf2.intValue() / 60, numValueOf2.intValue() % 60, numValueOf3 != null ? numValueOf3.intValue() : 0);
                zoneOffsetOfHoursMinutesSeconds2.getClass();
                return new wui(zoneOffsetOfHoursMinutesSeconds2);
            }
            ZoneOffset zoneOffsetOfTotalSeconds = ZoneOffset.ofTotalSeconds(numValueOf3 != null ? numValueOf3.intValue() : 0);
            zoneOffsetOfTotalSeconds.getClass();
            return new wui(zoneOffsetOfTotalSeconds);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // defpackage.xui
    public final Integer e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vy6)) {
            return false;
        }
        vy6 vy6Var = (vy6) obj;
        return e77.i(this.a, vy6Var.a) && e77.i(this.b, vy6Var.b) && e77.i(this.c, vy6Var.c) && e77.i(this.d, vy6Var.d);
    }

    @Override // defpackage.xui
    public final void f(Integer num) {
        this.d = num;
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = bool != null ? bool.hashCode() : 0;
        Integer num = this.b;
        int iHashCode2 = iHashCode + (num != null ? num.hashCode() : 0);
        Integer num2 = this.c;
        int iHashCode3 = iHashCode2 + (num2 != null ? num2.hashCode() : 0);
        Integer num3 = this.d;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    @Override // defpackage.xui
    public final void k(Integer num) {
        this.c = num;
    }

    @Override // defpackage.xui
    public final void l(Integer num) {
        this.b = num;
    }

    @Override // defpackage.xui
    public final void r(Boolean bool) {
        this.a = bool;
    }

    public final String toString() {
        String str;
        Boolean bool = this.a;
        if (bool != null) {
            str = bool.booleanValue() ? "-" : "+";
        } else {
            str = " ";
        }
        StringBuilder sb = new StringBuilder(str);
        Object obj = this.b;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append(':');
        Object obj2 = this.c;
        if (obj2 == null) {
            obj2 = "??";
        }
        sb.append(obj2);
        sb.append(':');
        Integer num = this.d;
        sb.append(num != null ? num : "??");
        return sb.toString();
    }

    @Override // defpackage.xui
    public final Integer y() {
        return this.b;
    }

    @Override // defpackage.xui
    public final Integer z() {
        return this.c;
    }
}
