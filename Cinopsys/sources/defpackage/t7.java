package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class t7 extends la3 {
    public ArrayList A;
    public Iterator B;
    public ArrayList C;
    public /* synthetic */ Object D;
    public final /* synthetic */ w7 E;
    public int F;
    public Map v;
    public dd3 w;
    public List x;
    public Map y;
    public LinkedHashSet z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(w7 w7Var, la3 la3Var) {
        super(la3Var);
        this.E = w7Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.d(null, null, null, this);
    }
}
