package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class qp4 implements x3b {
    public static final qp4 c = new qp4();

    @Override // defpackage.tcg
    public final Set a() {
        return tp4.q;
    }

    @Override // defpackage.tcg
    public final boolean c() {
        return true;
    }

    @Override // defpackage.tcg
    public final List d(String str) {
        str.getClass();
        return null;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof x3b) && ((x3b) obj).isEmpty();
    }

    @Override // defpackage.tcg
    public final boolean isEmpty() {
        return true;
    }

    @Override // defpackage.tcg
    public final Set names() {
        return tp4.q;
    }

    public final String toString() {
        return "Parameters " + tp4.q;
    }
}
