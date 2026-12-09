package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class yqj extends la3 {
    public Object A;
    public Object B;
    public za8 C;
    public /* synthetic */ Object D;
    public final /* synthetic */ zqj E;
    public int F;
    public List v;
    public Set w;
    public HashSet x;
    public ArrayList y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yqj(zqj zqjVar, la3 la3Var) {
        super(la3Var);
        this.E = zqjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.a(this);
    }
}
