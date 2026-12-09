package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nwj extends la3 {
    public List A;
    public int B;
    public byte C;
    public int D;
    public int E;
    public /* synthetic */ Object F;
    public final /* synthetic */ ixj G;
    public int H;
    public uch v;
    public o1d w;
    public HashSet x;
    public j1d y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nwj(ixj ixjVar, la3 la3Var) {
        super(la3Var);
        this.G = ixjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.j(null, this);
    }
}
