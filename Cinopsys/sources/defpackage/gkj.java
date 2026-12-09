package defpackage;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class gkj extends la3 {
    public String A;
    public vtg B;
    public Collection C;
    public Iterator D;
    public /* synthetic */ Object E;
    public final /* synthetic */ ikj F;
    public int G;
    public List v;
    public HashSet w;
    public List x;
    public Object y;
    public HashSet z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gkj(ikj ikjVar, la3 la3Var) {
        super(la3Var);
        this.F = ikjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.a(null, this);
    }
}
