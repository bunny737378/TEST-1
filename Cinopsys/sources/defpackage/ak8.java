package defpackage;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes3.dex */
public final class ak8 extends bk8 {
    public final bk8 b;

    public ak8(ReferenceQueue referenceQueue, Object obj, int i, bk8 bk8Var) {
        super(referenceQueue, obj, i);
        this.b = bk8Var;
    }

    @Override // defpackage.bk8, defpackage.rj8
    public final rj8 a() {
        return this.b;
    }
}
