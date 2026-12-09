package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class y9f extends la3 {
    public Iterator A;
    public /* synthetic */ Object B;
    public final /* synthetic */ daf C;
    public int D;
    public ArrayList v;
    public Iterator w;
    public wh9 x;
    public Set y;
    public HashSet z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9f(daf dafVar, la3 la3Var) {
        super(la3Var);
        this.C = dafVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.a(null, this);
    }
}
