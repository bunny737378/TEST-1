package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w25 implements igc {
    public final Object q;

    public /* synthetic */ w25(Object obj) {
        this.q = obj;
    }

    public static w25 a(Object obj) {
        if (obj != null) {
            return new w25(obj);
        }
        vbd.s("instance cannot be null");
        return null;
    }

    @Override // defpackage.kgc
    public final Object get() {
        return this.q;
    }
}
