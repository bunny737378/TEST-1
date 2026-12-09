package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class ut8 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ au8 B;
    public int C;
    public ArrayList v;
    public ArrayList w;
    public LinkedHashSet x;
    public Iterator y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut8(au8 au8Var, la3 la3Var) {
        super(la3Var);
        this.B = au8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.a(null, this);
    }
}
