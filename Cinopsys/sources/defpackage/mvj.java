package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mvj extends la3 {
    public String v;
    public List w;
    public /* synthetic */ Object x;
    public final /* synthetic */ wvj y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mvj(wvj wvjVar, la3 la3Var) {
        super(la3Var);
        this.y = wvjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.j(null, this);
    }
}
