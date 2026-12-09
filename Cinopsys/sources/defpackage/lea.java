package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lea extends la3 {
    public ArrayList v;
    public List w;
    public /* synthetic */ Object x;
    public final /* synthetic */ kfa y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lea(kfa kfaVar, la3 la3Var) {
        super(la3Var);
        this.y = kfaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.b(null, null, null, this);
    }
}
