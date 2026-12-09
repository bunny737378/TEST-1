package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fq8 extends fu5 implements ut5 {
    public static final fq8 z = new fq8(2, pv2.class, "maxOf", "maxOf(DD)D", 1);

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return Double.valueOf(Math.max(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
    }
}
