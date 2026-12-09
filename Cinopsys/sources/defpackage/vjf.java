package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vjf extends la3 {
    public Object A;
    public Iterator B;
    public wh9 C;
    public Iterator D;
    public boolean E;
    public /* synthetic */ Object F;
    public final /* synthetic */ jkf G;
    public int H;
    public List v;
    public pbd w;
    public ArrayList x;
    public HashSet y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vjf(jkf jkfVar, la3 la3Var) {
        super(la3Var);
        this.G = jkfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.p(null, false, this);
    }
}
