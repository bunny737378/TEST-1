package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class d68 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ u68 B;
    public int C;
    public String v;
    public String w;
    public ArrayList x;
    public Iterator y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d68(u68 u68Var, ja3 ja3Var) {
        super(ja3Var);
        this.B = u68Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.i(null, null, null, this);
    }
}
