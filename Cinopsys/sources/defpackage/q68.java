package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class q68 extends la3 {
    public Iterator A;
    public za8 B;
    public String C;
    public /* synthetic */ Object D;
    public final /* synthetic */ u68 E;
    public int F;
    public List v;
    public wv0 w;
    public Set x;
    public HashSet y;
    public ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q68(u68 u68Var, la3 la3Var) {
        super(la3Var);
        this.E = u68Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.w(this);
    }
}
