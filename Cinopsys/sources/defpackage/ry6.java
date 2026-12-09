package defpackage;

import j$.time.LocalDate;

/* JADX INFO: loaded from: classes3.dex */
public final class ry6 implements fgk, jq3, sa3 {
    public final wy6 a;
    public Integer b;
    public Integer c;
    public Integer d;

    public ry6(wy6 wy6Var, Integer num, Integer num2, Integer num3) {
        this.a = wy6Var;
        this.b = num;
        this.c = num2;
        this.d = num3;
    }

    @Override // defpackage.fgk
    public final Integer A() {
        return this.a.b;
    }

    @Override // defpackage.jq3
    public final void B(Integer num) {
        this.c = num;
    }

    @Override // defpackage.jq3
    public final void G(Integer num) {
        this.d = num;
    }

    @Override // defpackage.sa3
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ry6 a() {
        wy6 wy6Var = this.a;
        return new ry6(new wy6(wy6Var.a, wy6Var.b), this.b, this.c, this.d);
    }

    public final ea8 c() {
        ea8 ea8Var;
        int iIntValue;
        wy6 wy6Var = this.a;
        Integer num = wy6Var.a;
        kgk.a("year", num);
        int iIntValue2 = num.intValue();
        Integer num2 = this.d;
        if (num2 == null) {
            Integer num3 = wy6Var.b;
            kgk.a("monthNumber", num3);
            int iIntValue3 = num3.intValue();
            Integer num4 = this.b;
            kgk.a("day", num4);
            ea8Var = new ea8(iIntValue2, iIntValue3, num4.intValue());
        } else {
            ea8 ea8Var2 = new ea8(iIntValue2, 1, 1);
            int iIntValue4 = num2.intValue() - 1;
            eu3.Companion.getClass();
            ea8 ea8VarI = tl8.I(ea8Var2, iIntValue4, eu3.a);
            LocalDate localDate = ea8VarI.q;
            if (localDate.getYear() != iIntValue2) {
                throw new pt3("Can not create a LocalDate from the given input: the day of year is " + num2 + ", which is not a valid day of year for the year " + iIntValue2);
            }
            if (wy6Var.b != null) {
                int iX = gk7.x(ea8VarI.c());
                Integer num5 = wy6Var.b;
                if (num5 == null || iX != num5.intValue()) {
                    StringBuilder sb = new StringBuilder("Can not create a LocalDate from the given input: the day of year is ");
                    sb.append(num2);
                    sb.append(", which is ");
                    sb.append(ea8VarI.c());
                    sb.append(", but ");
                    throw new pt3(fk2.n(sb, wy6Var.b, " was specified as the month number"));
                }
            }
            if (this.b != null) {
                int dayOfMonth = localDate.getDayOfMonth();
                Integer num6 = this.b;
                if (num6 == null || dayOfMonth != num6.intValue()) {
                    StringBuilder sb2 = new StringBuilder("Can not create a LocalDate from the given input: the day of year is ");
                    sb2.append(num2);
                    sb2.append(", which is the day ");
                    sb2.append(localDate.getDayOfMonth());
                    sb2.append(" of ");
                    sb2.append(ea8VarI.c());
                    sb2.append(", but ");
                    throw new pt3(fk2.n(sb2, this.b, " was specified as the day of month"));
                }
            }
            ea8Var = ea8VarI;
        }
        Integer num7 = this.c;
        if (num7 == null || (iIntValue = num7.intValue()) == ez1.C(ea8Var.b())) {
            return ea8Var;
        }
        StringBuilder sb3 = new StringBuilder("Can not create a LocalDate from the given input: the day of week is ");
        sb3.append(ez1.d(iIntValue));
        sb3.append(" but the date is ");
        sb3.append(ea8Var);
        pu3 pu3VarB = ea8Var.b();
        sb3.append(", which is a ");
        sb3.append(pu3VarB);
        throw new pt3(sb3.toString());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ry6)) {
            return false;
        }
        ry6 ry6Var = (ry6) obj;
        return e77.i(this.a, ry6Var.a) && e77.i(this.b, ry6Var.b) && e77.i(this.c, ry6Var.c) && e77.i(this.d, ry6Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 29791;
        Integer num = this.b;
        int iHashCode2 = ((num != null ? num.hashCode() : 0) * 961) + iHashCode;
        Integer num2 = this.c;
        int iHashCode3 = ((num2 != null ? num2.hashCode() : 0) * 31) + iHashCode2;
        Integer num3 = this.d;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    @Override // defpackage.fgk
    public final void i(Integer num) {
        this.a.b = num;
    }

    @Override // defpackage.fgk
    public final Integer n() {
        return this.a.a;
    }

    @Override // defpackage.jq3
    public final Integer o() {
        return this.c;
    }

    @Override // defpackage.jq3
    public final Integer t() {
        return this.b;
    }

    public final String toString() {
        Integer num = this.d;
        wy6 wy6Var = this.a;
        if (num == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(wy6Var);
            sb.append('-');
            Object obj = this.b;
            if (obj == null) {
                obj = "??";
            }
            sb.append(obj);
            sb.append(" (day of week is ");
            Integer num2 = this.c;
            sb.append(num2 != null ? num2 : "??");
            sb.append(')');
            return sb.toString();
        }
        if (this.b == null && wy6Var.b == null) {
            StringBuilder sb2 = new StringBuilder("(");
            Object obj2 = wy6Var.a;
            if (obj2 == null) {
                obj2 = "??";
            }
            sb2.append(obj2);
            sb2.append(")-");
            sb2.append(this.d);
            sb2.append(" (day of week is ");
            Integer num3 = this.c;
            sb2.append(num3 != null ? num3 : "??");
            sb2.append(')');
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(wy6Var);
        sb3.append('-');
        Object obj3 = this.b;
        if (obj3 == null) {
            obj3 = "??";
        }
        sb3.append(obj3);
        sb3.append(" (day of week is ");
        Integer num4 = this.c;
        sb3.append(num4 != null ? num4 : "??");
        sb3.append(", day of year is ");
        sb3.append(this.d);
        sb3.append(')');
        return sb3.toString();
    }

    @Override // defpackage.jq3
    public final void u(Integer num) {
        this.b = num;
    }

    @Override // defpackage.jq3
    public final Integer w() {
        return this.d;
    }

    @Override // defpackage.fgk
    public final void x(Integer num) {
        this.a.a = num;
    }

    public /* synthetic */ ry6() {
        this(new wy6(null, null), null, null, null);
    }
}
