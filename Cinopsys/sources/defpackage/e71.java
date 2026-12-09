package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class e71 extends la3 {
    public Iterator A;
    public Object B;
    public /* synthetic */ Object C;
    public final /* synthetic */ g71 D;
    public int E;
    public u9e v;
    public String w;
    public List x;
    public Object y;
    public ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e71(g71 g71Var, la3 la3Var) {
        super(la3Var);
        this.D = g71Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.p(null, this);
    }
}
