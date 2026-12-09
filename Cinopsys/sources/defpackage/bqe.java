package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bqe {
    public final Object a;
    public final f4b b = tl8.B(wpe.a);
    public final f4b c = tl8.B(null);

    public bqe(Object obj) {
        this.a = obj;
    }

    public final ew a() {
        moe moeVar = (moe) this.c.getValue();
        if (moeVar != null) {
            return moeVar.E;
        }
        ds.i("Error: SharedContentState has not been added to a sharedElement/sharedBoundsmodifier yet. Therefore the internal state has not been initialized.");
        return null;
    }

    public final bqe b() {
        moe moeVar = (moe) this.c.getValue();
        if (moeVar == null) {
            ds.i("Error: SharedContentState has not been added to a sharedElement/sharedBoundsmodifier yet. Therefore the internal state has not been initialized.");
            return null;
        }
        moe moeVar2 = moeVar.F;
        if (moeVar2 != null) {
            return moeVar2.l();
        }
        return null;
    }

    public final void c() {
        this.b.setValue(wpe.a);
    }
}
