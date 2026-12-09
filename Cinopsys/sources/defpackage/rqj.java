package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class rqj extends la3 {
    public String A;
    public HashSet B;
    public m1d C;
    public int D;
    public /* synthetic */ Object E;
    public final /* synthetic */ xqj F;
    public int G;
    public boolean v;
    public m1d w;
    public LinkedHashMap x;
    public Iterator y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rqj(xqj xqjVar, la3 la3Var) {
        super(la3Var);
        this.F = xqjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.k(false, this);
    }
}
