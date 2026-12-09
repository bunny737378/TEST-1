package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ttj extends la3 {
    public int A;
    public int B;
    public boolean C;
    public boolean D;
    public /* synthetic */ Object E;
    public final /* synthetic */ utj F;
    public int G;
    public ArrayList v;
    public Integer w;
    public ArrayList x;
    public Set y;
    public j1d z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ttj(utj utjVar, la3 la3Var) {
        super(la3Var);
        this.F = utjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.a(this);
    }
}
