package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class oif extends la3 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public /* synthetic */ Object E;
    public final /* synthetic */ gjf F;
    public int G;
    public String v;
    public List w;
    public List x;
    public Collection y;
    public Collection z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oif(gjf gjfVar, la3 la3Var) {
        super(la3Var);
        this.F = gjfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.m(null, null, false, false, false, this);
    }
}
