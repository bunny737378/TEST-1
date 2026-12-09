package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class vv7 {
    public StringBuilder e;
    public String f;
    public char g;
    public StringBuilder h;
    public int a = 1;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public boolean i = false;

    public final void a() {
        if (this.i) {
            String strB = ky4.b(this.f);
            StringBuilder sb = this.h;
            String strB2 = sb != null ? ky4.b(sb.toString()) : null;
            String string = this.e.toString();
            uv7 uv7Var = new uv7();
            uv7Var.g = string;
            uv7Var.h = strB;
            uv7Var.i = strB2;
            ArrayList arrayList = this.d;
            uv7Var.g(arrayList);
            arrayList.clear();
            this.c.add(uv7Var);
            this.e = null;
            this.i = false;
            this.f = null;
            this.h = null;
        }
    }
}
