package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class fnf extends la3 {
    public Iterator A;
    public o9f B;
    public int C;
    public int D;
    public int E;
    public long F;
    public /* synthetic */ Object G;
    public final /* synthetic */ gnf H;
    public int I;
    public String v;
    public List w;
    public String x;
    public LinkedHashMap y;
    public ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fnf(gnf gnfVar, la3 la3Var) {
        super(la3Var);
        this.H = gnfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.a(this, null, null, null);
    }
}
