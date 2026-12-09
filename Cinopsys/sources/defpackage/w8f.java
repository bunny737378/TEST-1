package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class w8f extends la3 {
    public final /* synthetic */ x8f A;
    public int B;
    public String v;
    public ArrayList w;
    public Iterator x;
    public ArrayList y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8f(x8f x8fVar, la3 la3Var) {
        super(la3Var);
        this.A = x8fVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.m(null, null, null, this);
    }
}
