package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class mr7 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ or7 B;
    public int C;
    public ArrayList v;
    public HashMap w;
    public Iterator x;
    public wh9 y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr7(or7 or7Var, la3 la3Var) {
        super(la3Var);
        this.B = or7Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.a(null, this);
    }
}
