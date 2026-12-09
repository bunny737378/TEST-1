package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class jwj extends la3 {
    public List v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ ixj y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jwj(ixj ixjVar, ja3 ja3Var) {
        super(ja3Var);
        this.y = ixjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.f(null, this);
    }
}
