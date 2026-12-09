package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes2.dex */
public final class w1a extends la3 {
    public final /* synthetic */ x1a A;
    public int B;
    public v4a v;
    public FileInputStream w;
    public FileLock x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1a(x1a x1aVar, ja3 ja3Var) {
        super(ja3Var);
        this.A = x1aVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.d(this, null);
    }
}
