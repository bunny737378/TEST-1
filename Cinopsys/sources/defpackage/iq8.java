package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class iq8 extends fu5 implements ut5 {
    public static final iq8 z = new iq8(2, pv2.class, "minOf", "minOf(DD)D", 1);

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return Double.valueOf(Math.min(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
    }
}
