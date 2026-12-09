package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ief extends la3 {
    public Collection A;
    public Iterator B;
    public boolean C;
    public boolean D;
    public /* synthetic */ Object E;
    public final /* synthetic */ qef F;
    public int G;
    public List v;
    public um4 w;
    public qef x;
    public Serializable y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ief(qef qefVar, la3 la3Var) {
        super(la3Var);
        this.F = qefVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.x(null, false, false, null, this);
    }
}
