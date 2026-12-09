package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class pba extends la3 {
    public LinkedHashMap A;
    public Iterator B;
    public List C;
    public Map D;
    public Iterator E;
    public String F;
    public boolean G;
    public /* synthetic */ Object H;
    public final /* synthetic */ qba I;
    public int J;
    public wu4 v;
    public List w;
    public v4c x;
    public String y;
    public Map z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pba(qba qbaVar, ja3 ja3Var) {
        super(ja3Var);
        this.I = qbaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.H = obj;
        this.J |= Integer.MIN_VALUE;
        return this.I.a(null, null, false, null, this);
    }
}
