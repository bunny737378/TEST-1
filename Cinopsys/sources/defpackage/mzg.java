package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class mzg extends pua {
    public final String a;
    public final o83 b;
    public final byte[] c;

    public mzg(String str, o83 o83Var) {
        str.getClass();
        o83Var.getClass();
        this.a = str;
        this.b = o83Var;
        Charset charsetA = e93.a(o83Var);
        this.c = rn3.Z(str, charsetA == null ? g52.a : charsetA);
    }

    @Override // defpackage.qua
    public final Long a() {
        return Long.valueOf(this.c.length);
    }

    @Override // defpackage.qua
    public final o83 b() {
        return this.b;
    }

    @Override // defpackage.pua
    public final byte[] d() {
        return this.c;
    }

    public final String toString() {
        return "TextContent[" + this.b + "] \"" + xcg.x1(30, this.a) + '\"';
    }
}
