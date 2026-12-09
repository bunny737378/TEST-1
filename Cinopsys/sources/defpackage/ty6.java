package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ty6 implements m9h, sa3 {
    public Integer a;
    public Integer b;
    public en c;
    public Integer d;
    public Integer e;
    public Integer f;

    public ty6(Integer num, Integer num2, en enVar, Integer num3, Integer num4, Integer num5) {
        this.a = num;
        this.b = num2;
        this.c = enVar;
        this.d = num3;
        this.e = num4;
        this.f = num5;
    }

    @Override // defpackage.m9h
    public final void C(Integer num) {
        this.a = num;
    }

    @Override // defpackage.m9h
    public final Integer D() {
        return this.e;
    }

    @Override // defpackage.m9h
    public final void F(Integer num) {
        this.e = num;
    }

    @Override // defpackage.m9h
    public final Integer b() {
        return this.a;
    }

    @Override // defpackage.m9h
    public final en d() {
        return this.c;
    }

    @Override // defpackage.sa3
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final ty6 a() {
        return new ty6(this.a, this.b, this.c, this.d, this.e, this.f);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ty6)) {
            return false;
        }
        ty6 ty6Var = (ty6) obj;
        return e77.i(this.a, ty6Var.a) && e77.i(this.b, ty6Var.b) && this.c == ty6Var.c && e77.i(this.d, ty6Var.d) && e77.i(this.e, ty6Var.e) && e77.i(this.f, ty6Var.f);
    }

    public final bd8 f() {
        int iIntValue;
        int iIntValue2;
        Integer num = this.a;
        Integer num2 = this.b;
        en enVar = en.q;
        Integer numValueOf = null;
        if (num != null) {
            iIntValue = num.intValue();
            if (num2 != null && ((iIntValue + 11) % 12) + 1 != (iIntValue2 = num2.intValue())) {
                ds.g(bjb.i(iIntValue, iIntValue2, "Inconsistent hour and hour-of-am-pm: hour is ", ", but hour-of-am-pm is "));
                return null;
            }
            en enVar2 = this.c;
            if (enVar2 != null) {
                if ((enVar2 == enVar) != (iIntValue >= 12)) {
                    throw new IllegalArgumentException(("Inconsistent hour and the AM/PM marker: hour is " + iIntValue + ", but the AM/PM marker is " + enVar2).toString());
                }
            }
        } else {
            if (num2 != null) {
                int iIntValue3 = num2.intValue();
                en enVar3 = this.c;
                if (enVar3 != null) {
                    if (iIntValue3 == 12) {
                        iIntValue3 = 0;
                    }
                    numValueOf = Integer.valueOf(iIntValue3 + (enVar3 != enVar ? 0 : 12));
                }
            }
            if (numValueOf == null) {
                throw new pt3("Incomplete time: missing hour");
            }
            iIntValue = numValueOf.intValue();
        }
        Integer num3 = this.d;
        kgk.a("minute", num3);
        int iIntValue4 = num3.intValue();
        Integer num4 = this.e;
        int iIntValue5 = num4 != null ? num4.intValue() : 0;
        Integer num5 = this.f;
        return new bd8(iIntValue, iIntValue4, iIntValue5, num5 != null ? num5.intValue() : 0);
    }

    @Override // defpackage.m9h
    public final void g(Integer num) {
        this.b = num;
    }

    @Override // defpackage.m9h
    public final void h(Integer num) {
        this.f = num;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.b;
        int iIntValue2 = ((num2 != null ? num2.intValue() : 0) * 31) + iIntValue;
        en enVar = this.c;
        int iHashCode = ((enVar != null ? enVar.hashCode() : 0) * 31) + iIntValue2;
        Integer num3 = this.d;
        int iIntValue3 = ((num3 != null ? num3.intValue() : 0) * 31) + iHashCode;
        Integer num4 = this.e;
        int iIntValue4 = ((num4 != null ? num4.intValue() : 0) * 31) + iIntValue3;
        Integer num5 = this.f;
        return iIntValue4 + (num5 != null ? num5.intValue() : 0);
    }

    @Override // defpackage.m9h
    public final Integer j() {
        return this.d;
    }

    @Override // defpackage.m9h
    public final void m(Integer num) {
        this.d = num;
    }

    @Override // defpackage.m9h
    public final Integer q() {
        return this.f;
    }

    @Override // defpackage.m9h
    public final Integer s() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    public final String toString() {
        String strD1;
        StringBuilder sb = new StringBuilder();
        Object obj = this.a;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append(':');
        Object obj2 = this.d;
        if (obj2 == null) {
            obj2 = "??";
        }
        sb.append(obj2);
        sb.append(':');
        Integer num = this.e;
        sb.append(num != null ? num : "??");
        sb.append('.');
        Integer num2 = this.f;
        if (num2 != null) {
            String strValueOf = String.valueOf(num2.intValue());
            strD1 = xcg.d1(9 - strValueOf.length(), strValueOf);
            if (strD1 == null) {
                strD1 = "???";
            }
        } else {
            strD1 = "???";
        }
        sb.append(strD1);
        return sb.toString();
    }

    @Override // defpackage.m9h
    public final void v(en enVar) {
        this.c = enVar;
    }

    public /* synthetic */ ty6() {
        this(null, null, null, null, null, null);
    }
}
