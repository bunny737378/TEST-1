package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vdf extends la3 {
    public ya8 A;
    public Object B;
    public /* synthetic */ Object C;
    public final /* synthetic */ qef D;
    public int E;
    public String v;
    public List w;
    public HashSet x;
    public HashSet y;
    public ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vdf(qef qefVar, la3 la3Var) {
        super(la3Var);
        this.D = qefVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.h(null, null, null, this);
    }
}
