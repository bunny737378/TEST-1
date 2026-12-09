package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class kkj extends la3 {
    public Object A;
    public int B;
    public /* synthetic */ Object C;
    public final /* synthetic */ rkj D;
    public int E;
    public ArrayList v;
    public List w;
    public List x;
    public LinkedHashMap y;
    public Collection z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kkj(rkj rkjVar, la3 la3Var) {
        super(la3Var);
        this.D = rkjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.b(null, this);
    }
}
