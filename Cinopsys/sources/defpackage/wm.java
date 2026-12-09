package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wm extends fu5 implements ut5 {
    public static final wm z = new wm(2, ul8.class, "min", "min(II)I", 1);

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return Integer.valueOf(Math.min(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
