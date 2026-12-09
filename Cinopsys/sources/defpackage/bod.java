package defpackage;

import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public final class bod {
    public final ArrayList a;
    public int b = 0;
    public int c = 0;
    public v1g d;
    public int e;

    public bod(ArrayList arrayList) {
        this.d = new v1g("", null);
        this.e = 0;
        this.a = arrayList;
        if (arrayList.isEmpty()) {
            return;
        }
        a(0, 0);
        v1g v1gVar = (v1g) arrayList.get(0);
        this.d = v1gVar;
        this.e = v1gVar.a.length();
    }

    public final void a(int i, int i2) {
        ArrayList arrayList = this.a;
        if (i < 0 || i >= arrayList.size()) {
            ds.i(bjb.i(i, arrayList.size(), "Line index ", " out of range, number of lines: "));
            return;
        }
        v1g v1gVar = (v1g) arrayList.get(i);
        if (i2 < 0 || i2 > v1gVar.a.length()) {
            ds.i(bjb.i(i2, v1gVar.a.length(), "Index ", " out of range, line length: "));
        }
    }

    public final int b(char c) {
        int i = 0;
        while (true) {
            char cJ = j();
            if (cJ == 0) {
                return -1;
            }
            if (cJ == c) {
                return i;
            }
            i++;
            g();
        }
    }

    public final vc0 c(wpc wpcVar, wpc wpcVar2) {
        int i = wpcVar.t;
        int i2 = wpcVar.u;
        int i3 = wpcVar2.t;
        int i4 = wpcVar2.u;
        ArrayList arrayList = this.a;
        if (i == i3) {
            v1g v1gVar = (v1g) arrayList.get(i);
            CharSequence charSequenceSubSequence = v1gVar.a.subSequence(i2, i4);
            y1g y1gVar = v1gVar.b;
            v1g v1gVar2 = new v1g(charSequenceSubSequence, y1gVar != null ? y1gVar.a(i2, i4) : null);
            vc0 vc0Var = new vc0((byte) 4);
            vc0Var.b.add(v1gVar2);
            return vc0Var;
        }
        vc0 vc0Var2 = new vc0((byte) 4);
        v1g v1gVar3 = (v1g) arrayList.get(i);
        v1g v1gVarA = v1gVar3.a(i2, v1gVar3.a.length());
        ArrayList arrayList2 = vc0Var2.b;
        arrayList2.add(v1gVarA);
        while (true) {
            i++;
            if (i >= i3) {
                arrayList2.add(((v1g) arrayList.get(i3)).a(0, i4));
                return vc0Var2;
            }
            arrayList2.add((v1g) arrayList.get(i));
        }
    }

    public final boolean d() {
        return this.c < this.e || this.b < this.a.size() - 1;
    }

    public final int e(vjk vjkVar) {
        int i = 0;
        while (((BitSet) vjkVar.q).get(j())) {
            i++;
            g();
        }
        return i;
    }

    public final int f(char c) {
        int i = 0;
        while (j() == c) {
            i++;
            g();
        }
        return i;
    }

    public final void g() {
        int i = this.c + 1;
        this.c = i;
        if (i > this.e) {
            int i2 = this.b + 1;
            this.b = i2;
            ArrayList arrayList = this.a;
            if (i2 < arrayList.size()) {
                v1g v1gVar = (v1g) arrayList.get(this.b);
                this.d = v1gVar;
                this.e = v1gVar.a.length();
            } else {
                v1g v1gVar2 = new v1g("", null);
                this.d = v1gVar2;
                this.e = v1gVar2.a.length();
            }
            this.c = 0;
        }
    }

    public final boolean h(char c) {
        if (j() != c) {
            return false;
        }
        g();
        return true;
    }

    public final boolean i(String str) {
        int i = this.c;
        if (i < this.e && str.length() + i <= this.e) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (this.d.a.charAt(this.c + i2) == str.charAt(i2)) {
                }
            }
            this.c = str.length() + this.c;
            return true;
        }
        return false;
    }

    public final char j() {
        int i = this.c;
        if (i < this.e) {
            return this.d.a.charAt(i);
        }
        return this.b < this.a.size() + (-1) ? '\n' : (char) 0;
    }

    public final wpc k() {
        return new wpc(this.b, this.c, (byte) 4);
    }

    public final void l(wpc wpcVar) {
        int i = wpcVar.t;
        int i2 = wpcVar.u;
        a(i, i2);
        this.b = i;
        this.c = i2;
        v1g v1gVar = (v1g) this.a.get(i);
        this.d = v1gVar;
        this.e = v1gVar.a.length();
    }

    public final int m() {
        int i = 0;
        while (true) {
            char cJ = j();
            if (cJ != ' ') {
                switch (cJ) {
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        break;
                    default:
                        return i;
                }
            }
            i++;
            g();
        }
    }
}
