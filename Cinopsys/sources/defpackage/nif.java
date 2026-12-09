package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class nif extends la3 {
    public m1d A;
    public boolean B;
    public short C;
    public int D;
    public /* synthetic */ Object E;
    public final /* synthetic */ gjf F;
    public int G;
    public LinkedHashSet v;
    public LinkedHashSet w;
    public m1d x;
    public Iterator y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nif(gjf gjfVar, la3 la3Var) {
        super(la3Var);
        this.F = gjfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.l(null, false, null, this);
    }
}
