package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xm extends fu5 implements ut5 {
    public static final xm z = new xm(2, ul8.class, "max", "max(II)I", 1);

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return Integer.valueOf(Math.max(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
