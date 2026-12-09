package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xz2 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mge t;

    public /* synthetic */ xz2(mge mgeVar, byte b) {
        this.q = b;
        this.t = mgeVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        mge mgeVar = this.t;
        switch (b) {
            case 0:
                mgeVar.b.j(pce.a);
                break;
            case 1:
                mgeVar.g.e.j("settings");
                break;
            case 2:
                mgeVar.b.j(ofe.a);
                break;
            case 3:
                mgeVar.b.j(mde.a);
                break;
            case 4:
                mgeVar.b.j(dde.a);
                break;
            case 5:
                mgeVar.i.j("https://discord.gg/uSTkdmr");
                break;
            case 6:
                mgeVar.i.j("https://www.reddit.com/r/Cinopsys/");
                break;
            case 7:
                mgeVar.i.j("https://ko-fi.com/cinopsys");
                break;
            case 8:
                mgeVar.j.b();
                break;
            default:
                mgeVar.b.j(hde.a);
                break;
        }
        return woiVar;
    }
}
