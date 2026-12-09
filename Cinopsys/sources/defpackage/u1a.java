package defpackage;

import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class u1a extends la3 {
    public FileOutputStream v;
    public long w;
    public /* synthetic */ Object x;
    public final /* synthetic */ bg2 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1a(bg2 bg2Var, ja3 ja3Var) {
        super(ja3Var);
        this.y = bg2Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.p(null, this);
    }
}
