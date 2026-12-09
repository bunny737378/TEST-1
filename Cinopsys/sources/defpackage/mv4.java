package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mv4 extends la3 {
    public Object A;
    public /* synthetic */ Object B;
    public final /* synthetic */ nv4 C;
    public int D;
    public int v;
    public List w;
    public LinkedHashMap x;
    public Iterator y;
    public LinkedHashMap z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv4(nv4 nv4Var, la3 la3Var) {
        super(la3Var);
        this.C = nv4Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.a(0, null, null, this);
    }
}
