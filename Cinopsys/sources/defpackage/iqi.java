package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class iqi implements oa5 {
    public final gqi a;
    public final byte b;
    public final Integer c;
    public final byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public iqi(gqi gqiVar, int i, Integer num) {
        gqiVar.getClass();
        this.a = gqiVar;
        this.b = i;
        this.c = num;
        byte b = gqiVar.g;
        this.d = b;
        if (i < 0) {
            ds.g(tb2.k(i, "The minimum number of digits (", ") is negative"));
            throw null;
        }
        if (b < i) {
            z4.l(b, i, ") is less than the minimum number of digits (", "The maximum number of digits (");
            throw null;
        }
        if (num == null || num.intValue() > i) {
            return;
        }
        throw new IllegalArgumentException(("The space padding (" + num + ") should be more than the minimum number of digits (" + i + ')').toString());
    }

    @Override // defpackage.oa5
    public final c23 a() {
        new kne(1, this.a.a, nfc.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0, (byte) 19);
        c23 c23Var = new c23();
        byte b = this.b;
        if (b < 0) {
            ds.g(tb2.k(b, "The minimum number of digits (", ") is negative"));
            throw null;
        }
        if (b <= 9) {
            return this.c != null ? new c23() : c23Var;
        }
        ds.g(tb2.k(b, "The minimum number of digits (", ") exceeds the length of an Int"));
        throw null;
    }

    @Override // defpackage.oa5
    public final v4b b() {
        Integer numValueOf = Integer.valueOf(this.b);
        Integer numValueOf2 = Integer.valueOf(this.d);
        gqi gqiVar = this.a;
        return uh7.b0(numValueOf, numValueOf2, this.c, gqiVar.a, gqiVar.d, false);
    }

    @Override // defpackage.oa5
    public final /* bridge */ /* synthetic */ u0 c() {
        return this.a;
    }
}
