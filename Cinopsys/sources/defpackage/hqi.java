package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class hqi extends ika {
    public final Integer c;
    public final Integer d;
    public final lh0 e;
    public final boolean f;

    /* JADX WARN: Illegal instructions before constructor call */
    public hqi(Integer num, Integer num2, lh0 lh0Var, String str, boolean z) {
        Integer num3 = num.equals(num2) ? num : null;
        super(num3, str);
        this.c = num;
        this.d = num2;
        this.e = lh0Var;
        this.f = z;
        if (num3 == null || new u47(1, 9, 1).b(num3.intValue())) {
            return;
        }
        vm4.m("Invalid length for field ", str, ": ", num3);
        throw null;
    }

    @Override // defpackage.ika
    public final kka a(sa3 sa3Var, CharSequence charSequence, int i, int i2) {
        Integer numValueOf;
        charSequence.getClass();
        Integer num = this.d;
        if (num != null && i2 - i > num.intValue()) {
            return new xx6(num.intValue(), (byte) 3);
        }
        int i3 = i2 - i;
        Integer num2 = this.c;
        if (i3 < num2.intValue()) {
            return new xx6(num2.intValue(), (byte) 2);
        }
        int iCharAt = 0;
        while (true) {
            if (i >= i2) {
                numValueOf = Integer.valueOf(iCharAt);
                break;
            }
            iCharAt = (iCharAt * 10) + (charSequence.charAt(i) - '0');
            if (iCharAt < 0) {
                numValueOf = null;
                break;
            }
            i++;
        }
        if (numValueOf == null) {
            return g.Q;
        }
        boolean z = this.f;
        int iIntValue = numValueOf.intValue();
        if (z) {
            iIntValue = -iIntValue;
        }
        Object objI = this.e.i(sa3Var, Integer.valueOf(iIntValue));
        if (objI == null) {
            return null;
        }
        return new jka(objI);
    }
}
