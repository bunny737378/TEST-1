package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class vv2 {
    public static final /* synthetic */ long b = gf0.a.objectFieldOffset(vv2.class.getDeclaredField("_handled$volatile"));
    private volatile /* synthetic */ int _handled$volatile;
    public final Throwable a;

    public vv2(Throwable th, boolean z) {
        this.a = th;
        this._handled$volatile = z ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.a + ']';
    }
}
