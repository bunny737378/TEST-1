package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class a17 implements zj7, Serializable {
    public final Object q;

    public a17(Object obj) {
        this.q = obj;
    }

    @Override // defpackage.zj7
    public final boolean a() {
        return true;
    }

    @Override // defpackage.zj7
    public final Object getValue() {
        return this.q;
    }

    public final String toString() {
        return String.valueOf(this.q);
    }
}
