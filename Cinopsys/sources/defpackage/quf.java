package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class quf extends fu5 implements ut5 {
    public static final quf z = new quf(2, ul8.class, "min", "min(II)I", 1);

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return Integer.valueOf(Math.min(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
