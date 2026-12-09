package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import com.cinopsys.movieshows.R;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class tl8 {
    public static final float[] a = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};
    public static final long[] b = {-6499023860262858360L, -3512093806901185046L, -9112587656954322510L, -6779048552765515233L, -3862124672529506138L, -215969822234494768L, -7052510166537641086L, -4203951689744663454L, -643253593753441413L, -7319562523736982739L, -4537767136243840520L, -1060522901877412746L, -7580355841314464822L, -4863758783215693124L, -1468012460592228501L, -7835036815511224669L, -5182110000961642932L, -1865951482774665761L, -8083748704375247957L, -5492999862041672042L, -2254563809124702148L, -8326631408344020699L, -5796603242002637969L, -2634068034075909558L, -8563821548938525330L, -6093090917745768758L, -3004677628754823043L, -8795452545612846258L, -6382629663588669919L, -3366601061058449494L, -9021654690802612790L, -6665382345075878084L, -3720041912917459700L, -38366372719436721L, -6941508010590729807L, -4065198994811024355L, -469812725086392539L, -7211161980820077193L, -4402266457597708587L, -891147053569747830L, -7474495936122174250L, -4731433901725329908L, -1302606358729274481L, -7731658001846878407L, -5052886483881210105L, -1704422086424124727L, -7982792831656159810L, -5366805021142811859L, -2096820258001126919L, -8228041688891786181L, -5673366092687344822L, -2480021597431793123L, -8467542526035952558L, -5972742139117552794L, -2854241655469553088L, -8701430062309552536L, -6265101559459552766L, -3219690930897053053L, -8929835859451740015L, -6550608805887287114L, -3576574988931720989L, -9152888395723407474L, -6829424476226871438L, -3925094576856201394L, -294682202642863838L, -7101705404292871755L, -4265445736938701790L, -720121152745989333L, -7367604748107325189L, -4597819916706768583L, -1135588877456072824L, -7627272076051127371L, -4922404076636521310L, -1541319077368263733L, -7880853450996246689L, -5239380795317920458L, -1937539975720012668L, -8128491512466089774L, -5548928372155224313L, -2324474446766642487L, -8370325556870233411L, -5851220927660403859L, -2702340141148116920L, -8606491615858654931L, -6146428501395930760L, -3071349608317525546L, -8837122532839535322L, -6434717147622031249L, -3431710416100151157L, -9062348037703676329L, -6716249028702207507L, -3783625267450371480L, -117845565885576446L, -6991182506319567135L, -4127292114472071014L, -547429124662700864L, -7259672230555269896L, -4462904269766699466L, -966944318780986428L, -7521869226879198374L, -4790650515171610063L, -1376627125537124675L, -7777920981101784778L, -5110715207949843068L, -1776707991509915931L, -8027971522334779313L, -5423278384491086237L, -2167411962186469893L, -8272161504007625539L, -5728515861582144020L, -2548958808550292121L, -8510628282985014432L, -6026599335303880135L, -2921563150702462265L, -8743505996830120772L, -6317696477610263061L, -3285434578585440922L, -8970925639256982432L, -6601971030643840136L, -3640777769877412266L, -9193015133814464522L, -6879582898840692749L, -3987792605123478032L, -373054737976959636L, -7150688238876681629L, -4326674280168464132L, -796656831783192261L, -7415439547505577019L, -4657613415954583370L, -1210330751515841308L, -7673985747338482674L, -4980796165745715438L, -1614309188754756393L, -7926472270612804602L, -5296404319838617848L, -2008819381370884406L, -8173041140997884610L, -5604615407819967859L, -2394083241347571919L, -8413831053483314306L, -5905602798426754978L, -2770317479606055818L, -8648977452394866743L, -6199535797066195524L, -3137733727905356501L, -8878612607581929669L, -6486579741050024183L, -3496538657885142324L, -9102865688819295809L, -6766896092596731857L, -3846934097318526917L, -196981603220770742L, -7040642529654063570L, -4189117143640191558L, -624710411122851544L, -7307973034592864071L, -4523280274813692185L, -1042414325089727327L, -7569037980822161435L, -4849611457600313890L, -1450328303573004458L, -7823984217374209643L, -5168294253290374149L, -1848681798185579782L, -8072955151507069220L, -5479507920956448621L, -2237698882768172872L, -8316090829371189901L, -5783427518286599473L, -2617598379430861437L, -8553528014785370254L, -6080224000054324913L, -2988593981640518238L, -8785400266166405755L, -6370064314280619289L, -3350894374423386208L, -9011838011655698236L, -6653111496142234891L, -3704703351750405709L, -19193171260619233L, -6929524759678968877L, -4050219931171323192L, -451088895536766085L, -7199459587351560659L, -4387638465762062920L, -872862063775190746L, -7463067817500576073L, -4717148753448332187L, -1284749923383027329L, -7720497729755473937L, -5038936143766954517L, -1686984161281305242L, -7971894128441897632L, -5353181642124984136L, -2079791034228842266L, -8217398424034108273L, -5660062011615247437L, -2463391496091671392L, -8457148712698376476L, -5959749872445582691L, -2838001322129590460L, -8691279853972075893L, -6252413799037706963L, -3203831230369745799L, -8919923546622172981L, -6538218414850328322L, -3561087000135522498L, -9143208402725783417L, -6817324484979841368L, -3909969587797413806L, -275775966319379353L, -7089889006590693952L, -4250675239810979535L, -701658031336336515L, -7356065297226292178L, -4583395603105477319L, -1117558485454458744L, -7616003081050118571L, -4908317832885260310L, -1523711272679187483L, -7869848573065574033L, -5225624697904579637L, -1920344853953336643L, -8117744561361917258L, -5535494683275008668L, -2307682335666372931L, -8359830487432564938L, -5838102090863318269L, -2685941595151759932L, -8596242524610931813L, -6133617137336276863L, -3055335403242958174L, -8827113654667930715L, -6422206049907525490L, -3416071543957018958L, -9052573742614218705L, -6704031159840385477L, -3768352931373093942L, -98755145788979524L, -6979250993759194058L, -4112377723771604669L, -528786136287117932L, -7248020362820530564L, -4448339435098275301L, -948738275445456222L, -7510490449794491995L, -4776427043815727089L, -1358847786342270957L, -7766808894105001205L, -5096825099203863602L, -1759345355577441598L, -8017119874876982855L, -5409713825168840664L, -2150456263033662926L, -8261564192037121185L, -5715269221619013577L, -2532400508596379068L, -8500279345513818773L, -6013663163464885563L, -2905392935903719049L, -8733399612580906262L, -6305063497298744923L, -3269643353196043250L, -8961056123388608887L, -6589634135808373205L, -3625356651333078602L, -9183376934724255983L, -6867535149977932074L, -3972732919045027189L, -354230130378896082L, -7138922859127891907L, -4311967555482476980L, -778273425925708321L, -7403949918844649557L, -4643251380128424042L, -1192378206733142148L, -7662765406849295699L, -4966770740134231719L, -1596777406740401745L, -7915514906853832947L, -5282707615139903279L, -1991698500497491195L, -8162340590452013853L, -5591239719637629412L, -2377363631119648861L, -8403381297090862394L, -5892540602936190089L, -2753989735242849707L, -8638772612167862923L, -6186779746782440750L, -3121788665050663033L, -8868646943297746252L, -6474122660694794911L, -3480967307441105734L, -9093133594791772940L, -6754730975062328271L, -3831727700400522434L, -177973607073265139L, -7028762532061872568L, -4174267146649952806L, -606147914885053103L, -7296371474444240046L, -4508778324627912153L, -1024286887357502287L, -7557708332239520786L, -4835449396872013078L, -1432625727662628443L, -7812920107430224633L, -5154464115860392887L, -1831394126398103205L, -8062150356639896359L, -5466001927372482545L, -2220816390788215277L, -8305539271883716405L, -5770238071427257602L, -2601111570856684098L, -8543223759426509417L, -6067343680855748868L, -2972493582642298180L, -8775337516792518219L, -6357485877563259869L, -3335171328526686933L, -9002011107970261189L, -6640827866535438582L, -3689348814741910324L, Long.MIN_VALUE, -6917529027641081856L, -4035225266123964416L, -432345564227567616L, -7187745005283311616L, -4372995238176751616L, -854558029293551616L, -7451627795949551616L, -4702848726509551616L, -1266874889709551616L, -7709325833709551616L, -5024971273709551616L, -1669528073709551616L, -7960984073709551616L, -5339544073709551616L, -2062744073709551616L, -8206744073709551616L, -5646744073709551616L, -2446744073709551616L, -8446744073709551616L, -5946744073709551616L, -2821744073709551616L, -8681119073709551616L, -6239712823709551616L, -3187955011209551616L, -8910000909647051616L, -6525815118631426616L, -3545582879861895366L, -9133518327554766460L, -6805211891016070171L, -3894828845342699810L, -256850038250986858L, -7078060301547948643L, -4235889358507547899L, -683175679707046970L, -7344513827457986212L, -4568956265895094861L, -1099509313941480672L, -7604722348854507276L, -4894216917640746191L, -1506085128623544835L, -7858832233030797378L, -5211854272861108819L, -1903131822648998119L, -8106986416796705681L, -5522047002568494197L, -2290872734783229842L, -8349324486880600507L, -5824969590173362730L, -2669525969289315508L, -8585982758446904049L, -6120792429631242157L, -3039304518611664792L, -8817094351773372351L, -6409681921289327535L, -3400416383184271515L, -9042789267131251553L, -6691800565486676537L, -3753064688430957767L, -79644842111309304L, -6967307053960650171L, -4097447799023424810L, -510123730351893109L, -7236356359111015049L, -4433759430461380907L, -930513269649338230L, -7499099821171918250L, -4762188758037509908L, -1341049929119499481L, -7755685233340769032L, -5082920523248573386L, -1741964635633328828L, -8006256924911912374L, -5396135137712502563L, -2133482903713240300L, -8250955842461857044L, -5702008784649933400L, -2515824962385028846L, -8489919629131724885L, -6000713517987268202L, -2889205879056697349L, -8723282702051517699L, -6292417359137009220L, -3253835680493873621L, -8951176327949752869L, -6577284391509803182L, -3609919470959866074L, -9173728696990998152L, -6855474852811359786L, -3957657547586811828L, -335385916056126881L, -7127145225176161157L, -4297245513042813542L, -759870872876129024L, -7392448323188662496L, -4628874385558440216L, -1174406963520662366L, -7651533379841495835L, -4952730706374481889L, -1579227364540714458L, -7904546130479028392L, -5268996644671397586L, -1974559787411859078L, -8151628894773493780L, -5577850100039479321L, -2360626606621961247L, -8392920656779807636L, -5879464802547371641L, -2737644984756826647L, -8628557143114098510L, -6174010410465235234L, -3105826994654156138L, -8858670899299929442L, -6461652605697523899L, -3465379738694516970L, -9083391364325154962L, -6742553186979055799L, -3816505465296431844L, -158945813193151901L, -7016870160886801794L, -4159401682681114339L, -587566084924005019L, -7284757830718584993L, -4494261269970843337L, -1006140569036166268L, -7546366883288685774L, -4821272585683469313L, -1414904713676948737L, -7801844473689174817L, -5140619573684080617L, -1814088448677712867L, -8051334308064652398L, -5452481866653427593L, -2203916314889396588L, -8294976724446954723L, -5757034887131305500L, -2584607590486743971L, -8532908771695296838L, -6054449946191733143L, -2956376414312278525L, -8765264286586255934L, -6344894339805432014L, -3319431906329402113L, -8992173969096958177L, -6628531442943809817L, -3673978285252374367L, -9213765455923815836L, -6905520801477381891L, -4020214983419339459L, -413582710846786420L, -7176018221920323369L, -4358336758973016307L, -836234930288882479L, -7440175859071633406L, -4688533805412153853L, -1248981238337804412L, -7698142301602209614L, -5010991858575374113L, -1652053804791829737L, -7950062655635975442L, -5325892301117581398L, -2045679357969588844L, -8196078626372074883L, -5633412264537705700L, -2430079312244744221L, -8436328597794046994L, -5933724728815170839L, -2805469892591575644L, -8670947710510816634L, -6226998619711132888L, -3172062256211528206L, -8900067937773286985L, -6513398903789220827L, -3530062611309138130L, -9123818159709293187L, -6793086681209228580L, -3879672333084147821L, -237904397927796872L, -7066219276345954901L, -4221088077005055722L, -664674077828931749L, -7332950326284164199L, -4554501889427817345L, -1081441343357383777L, -7593429867239446717L, -4880101315621920492L, -1488440626100012711L, -7847804418953589800L, -5198069505264599346L, -1885900863153361279L, -8096217067111932656L, -5508585315462527915L, -2274045625900771990L, -8338807543829064350L, -5811823411358942533L, -2653093245771290262L, -8575712306248138270L, -6107954364382784934L, -3023256937051093263L, -8807064613298015146L, -6397144748195131028L, -3384744916816525881L, -9032994600651410532L, -6679557232386875260L, -3737760522056206171L, -60514634142869810L, -6955350673980375487L, -4082502324048081455L, -491441886632713915L, -7224680206786528053L, -4419164240055772162L, -912269281642327298L, -7487697328667536418L, -4747935642407032618L, -1323233534581402868L, -7744549986754458649L, -5069001465015685407L, -1724565812842218855L, -7995382660667468640L, -5382542307406947896L, -2116491865831296966L, -8240336443785642460L, -5688734536304665171L, -2499232151953443560L, -8479549122611984081L, -5987750384837592197L, -2873001962619602342L, -8713155254278333320L, -6279758049420528746L, -3238011543348273028L, -8941286242233752499L, -6564921784364802720L, -3594466212028615495L, -9164070410158966541L, -6843401994271320272L, -3942566474411762436L, -316522074587315140L, -7115355324258153819L, -4282508136895304370L, -741449152691742558L, -7380934748073420955L, -4614482416664388289L, -1156417002403097458L, -7640289654143017767L, -4938676049251384305L, -1561659043136842477L, -7893565929601608404L, -5255271393574622601L, -1957403223540890347L, -8140906042354138323L, -5564446534515285000L, -2343872149716718346L, -8382449121214030822L, -5866375383090150624L, -2721283210435300376L, -8618331034163144591L, -6161227774276542835L, -3089848699418290639L, -8848684464777513506L, -6449169562544503978L, -3449775934753242068L, -9073638986861858149L, -6730362715149934782L, -3801267375510030573L, -139898200960150313L, -7004965403241175802L, -4144520735624081848L, -568964901102714406L, -7273132090830278360L, -4479729095110460046L, -987975350460687153L, -7535013621679011327L, -4807081008671376254L, -1397165242411832414L, -7790757304148477115L, -5126760611758208489L, -1796764746270372707L, -8040506994060064798L, -5438947724147693094L, -2186998636757228463L, -8284403175614349646L, -5743817951090549153L, -2568086420435798537L, -8522583040413455942L, -6041542782089432023L, -2940242459184402125L, -8755180564631333184L, -6332289687361778576L, -3303676090774835316L, -8982326584375353929L, -6616222212041804507L, -3658591746624867729L, -9204148869281624187L, -6893500068174642330L, -4005189066790915008L, -394800315061255856L, -7164279224554366766L, -4343663012265570553L, -817892746904575288L, -7428711994456441411L, -4674203974643163860L, -1231068949876566920L, -7686947121313936181L, -4996997883215032323L, -1634561335591402499L, -7939129862385708418L, -5312226309554747619L, -2028596868516046619L, -8185402070463610993L};
    public static final Object c = new Object();
    public static final Object d = new Object();
    public static Thread e;
    public static volatile Handler f;

    public static final ea8 A(ea8 ea8Var, zq3 zq3Var) {
        ea8Var.getClass();
        zq3Var.getClass();
        int i = zq3Var.b;
        if (i != Integer.MIN_VALUE && zq3Var.d() != Integer.MIN_VALUE) {
            return ia8.c(ea8Var, new zq3(-((int) (zq3Var.g() / 12)), -zq3Var.d(), -i));
        }
        int iG = (int) (zq3Var.g() / 12);
        eu3.Companion.getClass();
        return z(z(z(ea8Var, iG, eu3.c), zq3Var.d(), eu3.b), i, eu3.a);
    }

    public static f4b B(Object obj) {
        return new f4b(obj, ya6.L);
    }

    public static final boolean C(kzf kzfVar, gt5 gt5Var) {
        int i;
        w2 w2Var;
        Object objJ;
        syf syfVarH;
        boolean zG;
        do {
            synchronized (c) {
                s5g s5gVar = kzfVar.q;
                s5gVar.getClass();
                s5g s5gVar2 = (s5g) xyf.g(s5gVar, kzfVar);
                i = s5gVar2.d;
                w2Var = s5gVar2.c;
            }
            w2Var.getClass();
            meb mebVarM = w2Var.m();
            objJ = gt5Var.j(mebVarM);
            w2 w2VarF = mebVarM.f();
            if (e77.i(w2VarF, w2Var)) {
                break;
            }
            s5g s5gVar3 = kzfVar.q;
            s5gVar3.getClass();
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zG = g((s5g) xyf.w(s5gVar3, kzfVar, syfVarH), i, w2VarF, true);
            }
            xyf.l(syfVarH, kzfVar);
        } while (!zG);
        return ((Boolean) objJ).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01ea  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r13 != '.') goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x00d5, code lost:
    
        r5 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long D(int r31, int r32, java.lang.String r33) {
        /*
            Method dump skipped, instruction units count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl8.D(int, int, java.lang.String):long");
    }

    public static final sr9 E(gt5 gt5Var) {
        return new dna(gt5Var);
    }

    public static final sr9 F(sr9 sr9Var, float f2, float f3) {
        return sr9Var.K(new sma(f2, f3, true));
    }

    public static sr9 G(sr9 sr9Var, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i & 2) != 0) {
            f3 = 0.0f;
        }
        return F(sr9Var, f2, f3);
    }

    public static final void H(zj7 zj7Var, String str, int i, int i2, String str2) {
        String string = xcg.y1(str.substring(i, i2)).toString();
        if (string.length() == 0) {
            return;
        }
        ((ArrayList) zj7Var.getValue()).add(new la6(string, str2));
    }

    public static final ea8 I(ea8 ea8Var, int i, xt3 xt3Var) {
        ea8Var.getClass();
        xt3Var.getClass();
        return ia8.b(ea8Var, i, xt3Var);
    }

    public static final byte[] J(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        j(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        return byteArray;
    }

    public static final void K(uu5 uu5Var) {
        uu5Var.b(new g8e((byte) 11), woi.a);
    }

    public static final Object L(Object obj) {
        return obj instanceof vv2 ? d26.q(((vv2) obj).a) : obj;
    }

    public static final ze M(ze zeVar, uu5 uu5Var, int i) {
        Object objT = uu5Var.T();
        ja3 ja3Var = null;
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = B(null);
            uu5Var.t0(objT);
        }
        e4a e4aVar = (e4a) objT;
        boolean zI = uu5Var.i(zeVar);
        Object objT2 = uu5Var.T();
        if (zI || objT2 == jy1Var) {
            objT2 = new vi((byte) 1, ja3Var, zeVar, e4aVar);
            uu5Var.t0(objT2);
        }
        jn4.h((ut5) objT2, uu5Var, zeVar);
        return zeVar == null ? (ze) e4aVar.getValue() : zeVar;
    }

    public static final e4a N(Object obj, uu5 uu5Var) {
        Object objT = uu5Var.T();
        if (objT == a13.a) {
            objT = B(obj);
            uu5Var.t0(objT);
        }
        e4a e4aVar = (e4a) objT;
        e4aVar.setValue(obj);
        return e4aVar;
    }

    public static Object O(et5 et5Var, ja3 ja3Var) {
        return i53.T(ip4.q, new vi(et5Var, null, (byte) 10), ja3Var);
    }

    public static final void P(ut5 ut5Var, uu5 uu5Var, Object obj) {
        if (uu5Var.T || !e77.i(uu5Var.T(), obj)) {
            uu5Var.t0(obj);
            uu5Var.b(ut5Var, obj);
        }
    }

    public static final long Q(long j, long j2, long j3, String str) {
        String property;
        int i = tvg.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long lI0 = edg.I0(10, property);
        if (lI0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lI0.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        StringBuilder sb = new StringBuilder("System property '");
        sb.append(str);
        sb.append("' should be in range ");
        sb.append(j2);
        bjb.B(sb, "..", j3, ", but is '");
        sb.append(jLongValue);
        sb.append('\'');
        throw new IllegalStateException(sb.toString().toString());
    }

    public static int R(int i, int i2, String str) {
        return (int) Q(i, 1L, (i2 & 8) != 0 ? Integer.MAX_VALUE : 2097150, str);
    }

    public static final ka4 S(nzh nzhVar) {
        rei reiVar;
        nzhVar.getClass();
        xzh xzhVar = nzhVar.o;
        String strValueOf = String.valueOf(xzhVar.a);
        String str = xzhVar.b;
        String str2 = nzhVar.a;
        String str3 = nzhVar.b;
        String str4 = nzhVar.c;
        Integer num = nzhVar.l;
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = nzhVar.n;
        oei oeiVar = nzhVar.p;
        String str5 = null;
        String str6 = oeiVar != null ? oeiVar.a : null;
        if (oeiVar != null && (reiVar = oeiVar.h) != null) {
            str5 = reiVar.a;
        }
        return new ka4(strValueOf, str, str2, str3, str4, iIntValue, num2, str6, str5, nzhVar.a());
    }

    public static final ka4 T(m4i m4iVar) {
        m4iVar.getClass();
        return new ka4(String.valueOf(m4iVar.e().a), m4iVar.e().b, m4iVar.h(), m4iVar.c(), m4iVar.j(), m4iVar.f(), m4iVar.g(), null, null, m4iVar.i());
    }

    public static final if9 U(h3i h3iVar) {
        List listA;
        String str;
        h3iVar.getClass();
        String strValueOf = String.valueOf(h3iVar.g().a);
        String strJ = h3iVar.j();
        k3i k3iVarH = h3iVar.h();
        return new if9(strValueOf, strJ, (String) null, (k3iVarH == null || (listA = k3iVarH.a()) == null || (str = (String) ql2.M0(listA)) == null) ? null : "https://".concat(str), h3iVar.i(), (Integer) null, 36);
    }

    public static final void V(int i, int i2) {
        if (i < 0 || i >= i2) {
            ds.l(cg5.j(i, i2, "index (", ") is out of bound of [0, ", ")"));
        }
    }

    public static void W(int i, int i2) {
        String strC;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strC = qqh.C("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    ds.i(bjb.C(i2, "negative size: "));
                    return;
                }
                strC = qqh.C("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strC);
        }
    }

    public static boolean X(Thread thread) {
        Thread thread2 = e;
        if (thread2 == null) {
            thread2 = Looper.getMainLooper().getThread();
            e = thread2;
        }
        return thread == thread2;
    }

    public static Handler Y() {
        if (f == null) {
            synchronized (d) {
                if (f == null) {
                    f = new Handler(Looper.getMainLooper());
                }
            }
        }
        return f;
    }

    public static void Z(int i, int i2) {
        if (i < 0 || i > i2) {
            ds.l(b0(i, i2, "index"));
        }
    }

    public static final void a(ze zeVar, final boolean z, float f2, final et5 et5Var, et5 et5Var2, final et5 et5Var3, final et5 et5Var4, final et5 et5Var5, final sr9 sr9Var, uu5 uu5Var, final int i) {
        ze zeVar2;
        float f3;
        Long l;
        int i2;
        int i3;
        boolean z2;
        et5 et5Var6;
        e4a e4aVar;
        sr9 sr9VarA;
        et5 et5Var7 = et5Var2;
        uu5 uu5Var2 = uu5Var;
        zeVar.getClass();
        long j = zeVar.h;
        et5Var.getClass();
        et5Var7.getClass();
        et5Var3.getClass();
        uu5Var2.k0(1211784548);
        int i4 = (uu5Var2.i(zeVar) ? 4 : 2) | i | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.d(f2) ? 256 : 128);
        if ((i & 3072) == 0) {
            i4 |= uu5Var2.i(et5Var) ? 2048 : 1024;
        }
        int i5 = i4 | (uu5Var2.i(et5Var7) ? 16384 : 8192) | (uu5Var2.i(et5Var4) ? 1048576 : 524288) | (uu5Var2.i(et5Var5) ? 8388608 : 4194304) | (uu5Var2.g(sr9Var) ? 67108864 : 33554432);
        if (uu5Var2.Y(i5 & 1, (i5 & 38347923) != 38347922)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                gu3 gu3Var = gu3.a;
                d4b d4bVar = new d4b(gu3.A());
                uu5Var2.t0(d4bVar);
                objT = d4bVar;
            }
            d4b d4bVar2 = (d4b) objT;
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = B(Boolean.FALSE);
                uu5Var2.t0(objT2);
            }
            e4a e4aVar2 = (e4a) objT2;
            Object objT3 = uu5Var2.T();
            if (objT3 == jy1Var) {
                objT3 = B(Boolean.FALSE);
                uu5Var2.t0(objT3);
            }
            e4a e4aVar3 = (e4a) objT3;
            l76 l76Var = (l76) uu5Var2.k(x13.h);
            Boolean boolValueOf = Boolean.valueOf(z);
            int i6 = i5 & 112;
            boolean z3 = i6 == 32;
            Object objT4 = uu5Var2.T();
            ja3 ja3Var = null;
            if (z3 || objT4 == jy1Var) {
                objT4 = new wd(z, e4aVar3, ja3Var, (byte) 1);
                uu5Var2.t0(objT4);
            }
            jn4.h((ut5) objT4, uu5Var2, boolValueOf);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            boolean z4 = i6 == 32;
            Object objT5 = uu5Var2.T();
            if (z4 || objT5 == jy1Var) {
                objT5 = new tj1(z, (Object) et5Var3, ja3Var, (byte) 2);
                uu5Var2.t0(objT5);
            }
            jn4.h((ut5) objT5, uu5Var2, boolValueOf2);
            Object objT6 = uu5Var2.T();
            if (objT6 == jy1Var) {
                objT6 = new z52(d4bVar2, ja3Var, (byte) 1);
                uu5Var2.t0(objT6);
            }
            jn4.h((ut5) objT6, uu5Var2, woi.a);
            Long lValueOf = Long.valueOf(d4bVar2.h());
            Long lValueOf2 = Long.valueOf(j);
            boolean zI = uu5Var2.i(zeVar) | ((i5 & 3670016) == 1048576);
            Object objT7 = uu5Var2.T();
            if (zI || objT7 == jy1Var) {
                l = lValueOf;
                i2 = i6;
                i3 = 32;
                z2 = true;
                xh xhVar = new xh(zeVar, et5Var4, e4aVar2, d4bVar2, (ja3) null);
                uu5Var2.t0(xhVar);
                objT7 = xhVar;
            } else {
                l = lValueOf;
                i2 = i6;
                i3 = 32;
                z2 = true;
            }
            jn4.i(l, lValueOf2, (ut5) objT7, uu5Var2);
            long jH = d4bVar2.h();
            long j2 = zeVar.g;
            long j3 = j - j2;
            float fT = j3 <= 0 ? 1.0f : zsk.t((jH - j2) / j3, 0.0f, 1.0f);
            boolean z5 = f2 > 0.0f ? z2 : false;
            sr9 sr9VarH = b3.h(24.0f, 24.0f, 24.0f, 24.0f, ttf.h(sr9Var, 48.0f));
            Object objT8 = uu5Var2.T();
            if (objT8 == jy1Var) {
                objT8 = tb2.h(uu5Var2);
            }
            c3a c3aVar = (c3a) objT8;
            if (et5Var5 == null) {
                uu5Var2.i0(1075761706);
                uu5Var2.r(false);
                et5Var6 = null;
            } else {
                uu5Var2.i0(1075761707);
                boolean zI2 = uu5Var2.i(r26) | uu5Var2.g(et5Var5);
                Object objT9 = uu5Var2.T();
                if (zI2 || objT9 == jy1Var) {
                    objT9 = new u01((Object) l76Var, (Object) et5Var5, (Object) e4aVar3, (byte) 6);
                    uu5Var2.t0(objT9);
                }
                uu5Var2.r(false);
                et5Var6 = (et5) objT9;
            }
            int i7 = i5;
            boolean z6 = (i2 == i3 ? z2 : false) | ((i7 & 7168) == 2048 ? z2 : false);
            Object objT10 = uu5Var2.T();
            if (z6 || objT10 == jy1Var) {
                e4aVar = e4aVar3;
                e72 e72Var = new e72(z, et5Var3, et5Var, e4aVar, (byte) 0);
                uu5Var2.t0(e72Var);
                objT10 = e72Var;
            } else {
                e4aVar = e4aVar3;
            }
            sr9 sr9VarJ0 = leg.J0(ayc.r(sr9VarH, c3aVar, null, false, null, null, et5Var6, (et5) objT10, 444), 4.0f, 0.0f, 12.0f, 0.0f, 10);
            qg1 qg1Var = xe8.E;
            ce0 ce0Var = jn4.a;
            xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z7 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z7) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            P(e00Var3, uu5Var2, numValueOf);
            K(uu5Var2);
            e00 e00Var4 = akd.w;
            P(e00Var4, uu5Var2, sr9VarF0);
            e4a e4aVar4 = e4aVar;
            boolean z8 = z5;
            ry1.d(e77.R(e77.i(r1.c, "movie") ? wh9.t : wh9.u, r1.m, r1.e, r1.d() ? zeVar.b : r1.j, uu5Var2, 0), fT, 44.0f, null, uu5Var, 3456);
            int i8 = i7 & 896;
            boolean z9 = i8 == 256 ? z2 : false;
            Object objT11 = uu5Var.T();
            if (z9 || objT11 == jy1Var) {
                f3 = f2;
                objT11 = new x22(f3, (byte) 15);
                uu5Var.t0(objT11);
            } else {
                f3 = f2;
            }
            sr9 sr9VarA2 = pr9.q;
            sr9 sr9VarZ = ick.Z(sr9VarA2, (gt5) objT11);
            if (z8) {
                uu5Var.i0(-1903763312);
                uu5Var.r(false);
                i7 = i7;
                sr9VarA = sr9VarA2;
            } else {
                uu5Var.i0(-1903762560);
                Object objT12 = uu5Var.T();
                if (objT12 == jy1Var) {
                    objT12 = new v52((byte) 2);
                    uu5Var.t0(objT12);
                }
                sr9VarA = a8e.a(sr9VarA2, (gt5) objT12);
                uu5Var.r(false);
            }
            sr9 sr9VarK = sr9VarZ.K(sr9VarA);
            xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var, 48);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarK);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            P(e00Var, uu5Var, xhdVarA2);
            P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            P(e00Var4, uu5Var, sr9VarF1);
            ayc.k(uu5Var, ttf.t(sr9VarA2, 8.0f));
            gu3 gu3Var2 = gu3.a;
            String strE0 = ual.e0(R.string.notification_ends_at, new Object[]{gu3.o(j)}, uu5Var);
            t5h t5hVar = akd.o(uu5Var).o;
            po5 po5Var = po5.y;
            int i9 = i7;
            boolean z10 = false;
            zeVar2 = r1;
            r4h.b(strE0, null, akd.n(uu5Var).q, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 1, 0, null, t5hVar, uu5Var, 1572864, 24576, 114618);
            ayc.k(uu5Var, ttf.t(sr9VarA2, 8.0f));
            tn1.a(0, uu5Var, v76.w(ttf.h(ttf.t(sr9VarA2, 1.0f), 20.0f), wl2.c(0.2f, akd.n(uu5Var).q), qt.e));
            ayc.k(uu5Var, ttf.t(sr9VarA2, 8.0f));
            r4h.b(zeVar2.d, ttf.v(sr9VarA2, 0.0f, 120.0f, 1), akd.n(uu5Var).q, null, 0L, null, po5Var, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).o, uu5Var, 1572912, 24960, 110520);
            uu5Var.r(true);
            ayc.k(uu5Var, new xj7(1.0f, true));
            sr9 sr9VarP = ttf.p(sr9VarA2, 24.0f);
            boolean z11 = i8 == 256;
            Object objT13 = uu5Var.T();
            if (z11 || objT13 == jy1Var) {
                objT13 = new x22(f3, (byte) 16);
                uu5Var.t0(objT13);
            }
            sr9 sr9VarZ2 = ick.Z(sr9VarP, (gt5) objT13);
            if (z8) {
                uu5Var.i0(-1903700656);
            } else {
                uu5Var.i0(-1903699904);
                Object objT14 = uu5Var.T();
                if (objT14 == jy1Var) {
                    objT14 = new v52((byte) 3);
                    uu5Var.t0(objT14);
                }
                sr9VarA2 = a8e.a(sr9VarA2, (gt5) objT14);
            }
            uu5Var.r(false);
            sr9 sr9VarK2 = sr9VarZ2.K(sr9VarA2);
            jhd jhdVar = khd.a;
            long jC = wl2.c(0.1f, akd.n(uu5Var).w);
            if ((57344 & i9) == 16384) {
                z10 = true;
            }
            Object objT15 = uu5Var.T();
            if (z10 || objT15 == jy1Var) {
                et5Var7 = et5Var2;
                objT15 = new pa0(et5Var7, e4aVar4, (byte) 9);
                uu5Var.t0(objT15);
            } else {
                et5Var7 = et5Var2;
            }
            gjg.c((et5) objT15, sr9VarK2, z8, jhdVar, jC, 0L, 0.0f, 0.0f, null, null, dok.z, uu5Var, 0, 992);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            zeVar2 = zeVar;
            f3 = f2;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final ze zeVar3 = zeVar2;
            final float f4 = f3;
            final et5 et5Var8 = et5Var7;
            f0dVarW.d = new ut5() { // from class: f72
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    tl8.a(zeVar3, z, f4, et5Var, et5Var8, et5Var3, et5Var4, et5Var5, sr9Var, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static void a0(int i, int i2, int i3) {
        String strB0;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strB0 = b0(i, i3, "start index");
            } else {
                strB0 = (i2 < 0 || i2 > i3) ? b0(i2, i3, "end index") : qqh.C("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strB0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:155:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:159:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:162:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:163:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:166:0x0517  */
    /* JADX WARN: Code duplicated, block: B:170:0x0533  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    /* JADX WARN: Code duplicated, block: B:46:0x0108  */
    /* JADX WARN: Code duplicated, block: B:47:0x0113  */
    /* JADX WARN: Code duplicated, block: B:49:0x011b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0126  */
    /* JADX WARN: Code duplicated, block: B:52:0x012e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0139  */
    /* JADX WARN: Code duplicated, block: B:55:0x0141  */
    /* JADX WARN: Code duplicated, block: B:56:0x014d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0155  */
    /* JADX WARN: Code duplicated, block: B:59:0x0161  */
    /* JADX WARN: Code duplicated, block: B:61:0x0169  */
    /* JADX WARN: Code duplicated, block: B:62:0x0175  */
    /* JADX WARN: Code duplicated, block: B:64:0x017d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0189  */
    /* JADX WARN: Code duplicated, block: B:67:0x0191  */
    /* JADX WARN: Code duplicated, block: B:68:0x019d  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:83:0x0200  */
    public static final void b(final fj3 fj3Var, uu5 uu5Var, int i) {
        byte b2;
        x68 x68Var;
        jy1 jy1Var;
        uu5 uu5Var2;
        final e4a e4aVar;
        jy1 jy1Var2;
        Object objT;
        boolean zG;
        Object objT2;
        za8 za8Var;
        boolean zI;
        Object objT3;
        boolean zI2;
        Object objT4;
        uu5 uu5Var3 = uu5Var;
        fj3Var.getClass();
        uu5Var3.k0(-1968694507);
        final byte b3 = 4;
        byte b4 = 2;
        int i2 = (i & 6) == 0 ? i | (uu5Var3.i(fj3Var) ? 4 : 2) : i;
        final byte b5 = 0;
        if (uu5Var3.Y(i2 & 1, (i2 & 3) != 2)) {
            e4a e4aVarB = zsk.B(fj3Var.j, uu5Var3);
            Context context = (Context) uu5Var3.k(st.b);
            Object objT5 = uu5Var3.T();
            ja3 ja3Var = null;
            jy1 jy1Var3 = a13.a;
            if (objT5 == jy1Var3) {
                objT5 = B(null);
                uu5Var3.t0(objT5);
            }
            e4a e4aVar2 = (e4a) objT5;
            String strE0 = ((yj3) e4aVarB.getValue()).l;
            if (strE0 == null) {
                uu5Var3.i0(-1599238262);
                uu5Var3.r(false);
                strE0 = null;
            } else {
                uu5Var3.i0(-1599238261);
                uu5Var3.i0(-1990528654);
                Integer numG0 = edg.G0(10, xcg.r1(strE0, ":", ""));
                int iIntValue = numG0 != null ? numG0.intValue() : 0;
                String strU1 = xcg.u1(strE0, ":");
                int iHashCode = strU1.hashCode();
                if (iHashCode != -1052392998) {
                    if (iHashCode == -268962756) {
                        if (!strU1.equals("error_list_full_with_count")) {
                            uu5Var3.i0(774865200);
                            uu5Var3.r(false);
                            switch (strE0) {
                                case "error_list_limit_reached":
                                    strE0 = cg5.l(uu5Var3, -1637567261, R.string.error_list_limit_reached, uu5Var3, false);
                                    break;
                                case "error_failed_update_list":
                                    strE0 = cg5.l(uu5Var3, -1637558813, R.string.error_failed_update_list, uu5Var3, false);
                                    break;
                                case "error_failed_create_list":
                                    strE0 = cg5.l(uu5Var3, -1637561629, R.string.error_failed_create_list, uu5Var3, false);
                                    break;
                                case "error_list_read_only":
                                    strE0 = cg5.l(uu5Var3, -1637536033, R.string.error_list_read_only, uu5Var3, false);
                                    break;
                                case "error_list_full_backend":
                                    strE0 = cg5.l(uu5Var3, -1637538686, R.string.error_list_full_backend, uu5Var3, false);
                                    break;
                                case "error_user_not_logged_in":
                                    strE0 = cg5.l(uu5Var3, -1637570077, R.string.error_user_not_logged_in, uu5Var3, false);
                                    break;
                                case "error_network":
                                    strE0 = cg5.l(uu5Var3, -1637544456, R.string.error_network, uu5Var3, false);
                                    break;
                                case "error_failed_add_to_list":
                                    strE0 = cg5.l(uu5Var3, -1637553181, R.string.error_failed_add_to_list, uu5Var3, false);
                                    break;
                                case "error_failed_fetch_lists":
                                    strE0 = cg5.l(uu5Var3, -1637564445, R.string.error_failed_fetch_lists, uu5Var3, false);
                                    break;
                                case "error_failed_remove_from_list":
                                    strE0 = cg5.l(uu5Var3, -1637550200, R.string.error_failed_remove_from_list, uu5Var3, false);
                                    break;
                                case "error_failed_fetch_list_items":
                                    strE0 = cg5.l(uu5Var3, -1637547064, R.string.error_failed_fetch_list_items, uu5Var3, false);
                                    break;
                                case "error_list_limit_reached_backend":
                                    strE0 = cg5.l(uu5Var3, -1637541717, R.string.error_list_limit_reached_backend, uu5Var3, false);
                                    break;
                                case "error_failed_delete_list":
                                    strE0 = cg5.l(uu5Var3, -1637555997, R.string.error_failed_delete_list, uu5Var3, false);
                                    break;
                                default:
                                    uu5Var3.i0(-1637534086);
                                    uu5Var3.r(false);
                                    break;
                            }
                        } else {
                            uu5Var3.i0(774665839);
                            strE0 = ual.e0(R.string.error_list_full_with_count, new Object[]{Integer.valueOf(iIntValue)}, uu5Var3);
                            uu5Var3.r(false);
                        }
                    } else if (iHashCode != 160643313 || !strU1.equals("error_list_limit_reached_with_count")) {
                        uu5Var3.i0(774865200);
                        uu5Var3.r(false);
                        switch (strE0) {
                            case -2014225788:
                                if (!strE0.equals("error_list_limit_reached")) {
                                    strE0 = cg5.l(uu5Var3, -1637567261, R.string.error_list_limit_reached, uu5Var3, false);
                                } else {
                                    uu5Var3.i0(-1637534086);
                                    uu5Var3.r(false);
                                }
                                break;
                            case -1658147607:
                                if (!strE0.equals("error_failed_update_list")) {
                                    uu5Var3.i0(-1637534086);
                                    uu5Var3.r(false);
                                } else {
                                    strE0 = cg5.l(uu5Var3, -1637558813, R.string.error_failed_update_list, uu5Var3, false);
                                }
                                break;
                            case -1578275690:
                                if (!strE0.equals("error_failed_create_list")) {
                                    uu5Var3.i0(-1637534086);
                                    uu5Var3.r(false);
                                } else {
                                    strE0 = cg5.l(uu5Var3, -1637561629, R.string.error_failed_create_list, uu5Var3, false);
                                }
                                break;
                            case -1252633237:
                                if (!strE0.equals("error_list_read_only")) {
                                    uu5Var3.i0(-1637534086);
                                    uu5Var3.r(false);
                                } else {
                                    strE0 = cg5.l(uu5Var3, -1637536033, R.string.error_list_read_only, uu5Var3, false);
                                }
                                break;
                            case -1231207314:
                                if (!strE0.equals("error_list_full_backend")) {
                                    uu5Var3.i0(-1637534086);
                                    uu5Var3.r(false);
                                } else {
                                    strE0 = cg5.l(uu5Var3, -1637538686, R.string.error_list_full_backend, uu5Var3, false);
                                }
                                break;
                            case -1169976135:
                                if (!strE0.equals("error_user_not_logged_in")) {
                                    uu5Var3.i0(-1637534086);
                                    uu5Var3.r(false);
                                } else {
                                    strE0 = cg5.l(uu5Var3, -1637570077, R.string.error_user_not_logged_in, uu5Var3, false);
                                }
                                break;
                            case -1050195209:
                                if (!strE0.equals("error_network")) {
                                    uu5Var3.i0(-1637534086);
                                    uu5Var3.r(false);
                                } else {
                                    strE0 = cg5.l(uu5Var3, -1637544456, R.string.error_network, uu5Var3, false);
                                }
                                break;
                            case -920025895:
                                if (!strE0.equals("error_failed_add_to_list")) {
                                    uu5Var3.i0(-1637534086);
                                    uu5Var3.r(false);
                                } else {
                                    strE0 = cg5.l(uu5Var3, -1637553181, R.string.error_failed_add_to_list, uu5Var3, false);
                                }
                                break;
                            case -195837851:
                                if (!strE0.equals("error_failed_fetch_lists")) {
                                    uu5Var3.i0(-1637534086);
                                    uu5Var3.r(false);
                                } else {
                                    strE0 = cg5.l(uu5Var3, -1637564445, R.string.error_failed_fetch_lists, uu5Var3, false);
                                }
                                break;
                            case -106751837:
                                if (!strE0.equals("error_failed_remove_from_list")) {
                                    uu5Var3.i0(-1637534086);
                                    uu5Var3.r(false);
                                } else {
                                    strE0 = cg5.l(uu5Var3, -1637550200, R.string.error_failed_remove_from_list, uu5Var3, false);
                                }
                                break;
                            case -96816625:
                                if (!strE0.equals("error_failed_fetch_list_items")) {
                                    uu5Var3.i0(-1637534086);
                                    uu5Var3.r(false);
                                } else {
                                    strE0 = cg5.l(uu5Var3, -1637547064, R.string.error_failed_fetch_list_items, uu5Var3, false);
                                }
                                break;
                            case 18760665:
                                if (!strE0.equals("error_list_limit_reached_backend")) {
                                    uu5Var3.i0(-1637534086);
                                    uu5Var3.r(false);
                                } else {
                                    strE0 = cg5.l(uu5Var3, -1637541717, R.string.error_list_limit_reached_backend, uu5Var3, false);
                                }
                                break;
                            case 2088443207:
                                if (!strE0.equals("error_failed_delete_list")) {
                                    uu5Var3.i0(-1637534086);
                                    uu5Var3.r(false);
                                } else {
                                    strE0 = cg5.l(uu5Var3, -1637555997, R.string.error_failed_delete_list, uu5Var3, false);
                                }
                                break;
                            default:
                                uu5Var3.i0(-1637534086);
                                uu5Var3.r(false);
                                break;
                        }
                    } else {
                        uu5Var3.i0(774552038);
                        strE0 = ual.e0(R.string.error_list_limit_reached_with_count, new Object[]{Integer.valueOf(iIntValue)}, uu5Var3);
                        uu5Var3.r(false);
                    }
                } else if (!strU1.equals("error_list_items_total_with_count")) {
                    uu5Var3.i0(774865200);
                    uu5Var3.r(false);
                    switch (strE0) {
                        case -2014225788:
                            if (!strE0.equals("error_list_limit_reached")) {
                                strE0 = cg5.l(uu5Var3, -1637567261, R.string.error_list_limit_reached, uu5Var3, false);
                            } else {
                                uu5Var3.i0(-1637534086);
                                uu5Var3.r(false);
                            }
                            break;
                        case -1658147607:
                            if (!strE0.equals("error_failed_update_list")) {
                                uu5Var3.i0(-1637534086);
                                uu5Var3.r(false);
                            } else {
                                strE0 = cg5.l(uu5Var3, -1637558813, R.string.error_failed_update_list, uu5Var3, false);
                            }
                            break;
                        case -1578275690:
                            if (!strE0.equals("error_failed_create_list")) {
                                uu5Var3.i0(-1637534086);
                                uu5Var3.r(false);
                            } else {
                                strE0 = cg5.l(uu5Var3, -1637561629, R.string.error_failed_create_list, uu5Var3, false);
                            }
                            break;
                        case -1252633237:
                            if (!strE0.equals("error_list_read_only")) {
                                uu5Var3.i0(-1637534086);
                                uu5Var3.r(false);
                            } else {
                                strE0 = cg5.l(uu5Var3, -1637536033, R.string.error_list_read_only, uu5Var3, false);
                            }
                            break;
                        case -1231207314:
                            if (!strE0.equals("error_list_full_backend")) {
                                uu5Var3.i0(-1637534086);
                                uu5Var3.r(false);
                            } else {
                                strE0 = cg5.l(uu5Var3, -1637538686, R.string.error_list_full_backend, uu5Var3, false);
                            }
                            break;
                        case -1169976135:
                            if (!strE0.equals("error_user_not_logged_in")) {
                                uu5Var3.i0(-1637534086);
                                uu5Var3.r(false);
                            } else {
                                strE0 = cg5.l(uu5Var3, -1637570077, R.string.error_user_not_logged_in, uu5Var3, false);
                            }
                            break;
                        case -1050195209:
                            if (!strE0.equals("error_network")) {
                                uu5Var3.i0(-1637534086);
                                uu5Var3.r(false);
                            } else {
                                strE0 = cg5.l(uu5Var3, -1637544456, R.string.error_network, uu5Var3, false);
                            }
                            break;
                        case -920025895:
                            if (!strE0.equals("error_failed_add_to_list")) {
                                uu5Var3.i0(-1637534086);
                                uu5Var3.r(false);
                            } else {
                                strE0 = cg5.l(uu5Var3, -1637553181, R.string.error_failed_add_to_list, uu5Var3, false);
                            }
                            break;
                        case -195837851:
                            if (!strE0.equals("error_failed_fetch_lists")) {
                                uu5Var3.i0(-1637534086);
                                uu5Var3.r(false);
                            } else {
                                strE0 = cg5.l(uu5Var3, -1637564445, R.string.error_failed_fetch_lists, uu5Var3, false);
                            }
                            break;
                        case -106751837:
                            if (!strE0.equals("error_failed_remove_from_list")) {
                                uu5Var3.i0(-1637534086);
                                uu5Var3.r(false);
                            } else {
                                strE0 = cg5.l(uu5Var3, -1637550200, R.string.error_failed_remove_from_list, uu5Var3, false);
                            }
                            break;
                        case -96816625:
                            if (!strE0.equals("error_failed_fetch_list_items")) {
                                uu5Var3.i0(-1637534086);
                                uu5Var3.r(false);
                            } else {
                                strE0 = cg5.l(uu5Var3, -1637547064, R.string.error_failed_fetch_list_items, uu5Var3, false);
                            }
                            break;
                        case 18760665:
                            if (!strE0.equals("error_list_limit_reached_backend")) {
                                uu5Var3.i0(-1637534086);
                                uu5Var3.r(false);
                            } else {
                                strE0 = cg5.l(uu5Var3, -1637541717, R.string.error_list_limit_reached_backend, uu5Var3, false);
                            }
                            break;
                        case 2088443207:
                            if (!strE0.equals("error_failed_delete_list")) {
                                uu5Var3.i0(-1637534086);
                                uu5Var3.r(false);
                            } else {
                                strE0 = cg5.l(uu5Var3, -1637555997, R.string.error_failed_delete_list, uu5Var3, false);
                            }
                            break;
                        default:
                            uu5Var3.i0(-1637534086);
                            uu5Var3.r(false);
                            break;
                    }
                } else {
                    uu5Var3.i0(774790056);
                    strE0 = ual.e0(R.string.error_list_items_total_with_count, new Object[]{Integer.valueOf(iIntValue)}, uu5Var3);
                    uu5Var3.r(false);
                }
                uu5Var3.r(false);
                uu5Var3.r(false);
            }
            String str = ((yj3) e4aVarB.getValue()).l;
            boolean zG2 = uu5Var3.g(strE0) | uu5Var3.i(context) | uu5Var3.i(fj3Var);
            Object objT6 = uu5Var3.T();
            if (zG2 || objT6 == jy1Var3) {
                objT6 = new dc1(strE0, context, fj3Var, (ja3) null);
                uu5Var3.t0(objT6);
            }
            jn4.h((ut5) objT6, uu5Var3, str);
            String str2 = ((yj3) e4aVarB.getValue()).m;
            boolean zG3 = uu5Var3.g(e4aVarB) | uu5Var3.i(fj3Var);
            Object objT7 = uu5Var3.T();
            byte b6 = 5;
            if (zG3 || objT7 == jy1Var3) {
                objT7 = new vi(b6, ja3Var, e4aVarB, fj3Var);
                uu5Var3.t0(objT7);
            }
            jn4.h((ut5) objT7, uu5Var3, str2);
            final byte b7 = 3;
            if (!((yj3) e4aVarB.getValue()).a || ((yj3) e4aVarB.getValue()).b == null) {
                x68Var = null;
                jy1Var = jy1Var3;
                uu5Var2 = uu5Var3;
                e4aVar = e4aVar2;
                uu5Var2.i0(-1598255251);
                uu5Var2.r(false);
            } else {
                uu5Var3.i0(-1598775152);
                nj3 nj3Var = ((yj3) e4aVarB.getValue()).b;
                nj3Var.getClass();
                List list = ((yj3) e4aVarB.getValue()).c;
                tdb tdbVar = ((yj3) e4aVarB.getValue()).d;
                deb debVar = ((yj3) e4aVarB.getValue()).e;
                ((yj3) e4aVarB.getValue()).getClass();
                boolean zI3 = uu5Var3.i(fj3Var);
                Object objT8 = uu5Var3.T();
                if (zI3 || objT8 == jy1Var3) {
                    objT8 = new gt5() { // from class: gj3
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            byte b8 = b5;
                            woi woiVar = woi.a;
                            fj3 fj3Var2 = fj3Var;
                            switch (b8) {
                                case 0:
                                    za8 za8Var2 = (za8) obj;
                                    za8Var2.getClass();
                                    fj3Var2.p(za8Var2.b);
                                    break;
                                default:
                                    jg3 jg3Var = (jg3) obj;
                                    jg3Var.getClass();
                                    fj3Var2.getClass();
                                    i53.A(e9e.r(fj3Var2), null, null, new l6((byte) 9, (ja3) null, (Object) fj3Var2, (Object) jg3Var), 3);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var3.t0(objT8);
                }
                gt5 gt5Var = (gt5) objT8;
                boolean zI4 = uu5Var3.i(fj3Var);
                Object objT9 = uu5Var3.T();
                if (zI4 || objT9 == jy1Var3) {
                    objT9 = new et5() { // from class: ij3
                        @Override // defpackage.et5
                        public final Object b() {
                            Object value;
                            Object value2;
                            Object value3;
                            Object value4;
                            byte b8 = b7;
                            woi woiVar = woi.a;
                            fj3 fj3Var2 = fj3Var;
                            switch (b8) {
                                case 0:
                                    n5g n5gVar = fj3Var2.i;
                                    do {
                                        value = n5gVar.getValue();
                                    } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553919)));
                                    break;
                                case 1:
                                    n5g n5gVar2 = fj3Var2.i;
                                    do {
                                        value2 = n5gVar2.getValue();
                                    } while (!n5gVar2.i(value2, yj3.a((yj3) value2, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553407)));
                                    break;
                                case 2:
                                    n5g n5gVar3 = fj3Var2.i;
                                    do {
                                        value3 = n5gVar3.getValue();
                                    } while (!n5gVar3.i(value3, yj3.a((yj3) value3, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33552383)));
                                    break;
                                case 3:
                                    fj3Var2.l();
                                    break;
                                default:
                                    fj3Var2.g();
                                    n5g n5gVar4 = fj3Var2.i;
                                    do {
                                        value4 = n5gVar4.getValue();
                                    } while (!n5gVar4.i(value4, yj3.a((yj3) value4, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33551868)));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var3.t0(objT9);
                }
                et5 et5Var = (et5) objT9;
                Object objT10 = uu5Var3.T();
                if (objT10 == jy1Var3) {
                    objT10 = new qe2(e4aVar2, b4);
                    uu5Var3.t0(objT10);
                }
                gt5 gt5Var2 = (gt5) objT10;
                boolean zI5 = uu5Var3.i(fj3Var);
                Object objT11 = uu5Var3.T();
                if (zI5 || objT11 == jy1Var3) {
                    objT11 = new et5() { // from class: ij3
                        @Override // defpackage.et5
                        public final Object b() {
                            Object value;
                            Object value2;
                            Object value3;
                            Object value4;
                            byte b8 = b3;
                            woi woiVar = woi.a;
                            fj3 fj3Var2 = fj3Var;
                            switch (b8) {
                                case 0:
                                    n5g n5gVar = fj3Var2.i;
                                    do {
                                        value = n5gVar.getValue();
                                    } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553919)));
                                    break;
                                case 1:
                                    n5g n5gVar2 = fj3Var2.i;
                                    do {
                                        value2 = n5gVar2.getValue();
                                    } while (!n5gVar2.i(value2, yj3.a((yj3) value2, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553407)));
                                    break;
                                case 2:
                                    n5g n5gVar3 = fj3Var2.i;
                                    do {
                                        value3 = n5gVar3.getValue();
                                    } while (!n5gVar3.i(value3, yj3.a((yj3) value3, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33552383)));
                                    break;
                                case 3:
                                    fj3Var2.l();
                                    break;
                                default:
                                    fj3Var2.g();
                                    n5g n5gVar4 = fj3Var2.i;
                                    do {
                                        value4 = n5gVar4.getValue();
                                    } while (!n5gVar4.i(value4, yj3.a((yj3) value4, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33551868)));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var3.t0(objT11);
                }
                jy1Var = jy1Var3;
                x68Var = null;
                e4aVar = e4aVar2;
                yy1.p(nj3Var, list, tdbVar, debVar, gt5Var, et5Var, gt5Var2, (et5) objT11, null, uu5Var3, 12582912);
                uu5Var2 = uu5Var3;
                uu5Var2.r(false);
            }
            final za8 za8Var2 = (za8) e4aVar.getValue();
            if (za8Var2 == null) {
                uu5Var2.i0(-1598221152);
                uu5Var2.r(false);
                uu5Var3 = uu5Var2;
            } else {
                uu5Var2.i0(-1598221151);
                String str3 = za8Var2.e;
                Object objT12 = uu5Var2.T();
                if (objT12 == jy1Var) {
                    objT12 = new sl1(e4aVar, (byte) 3);
                    uu5Var2.t0(objT12);
                }
                et5 et5Var2 = (et5) objT12;
                boolean zI6 = uu5Var2.i(fj3Var) | uu5Var2.i(za8Var2);
                Object objT13 = uu5Var2.T();
                if (zI6 || objT13 == jy1Var) {
                    objT13 = new et5() { // from class: hj3
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b8 = b5;
                            woi woiVar = woi.a;
                            e4a e4aVar3 = e4aVar;
                            za8 za8Var3 = za8Var2;
                            fj3 fj3Var2 = fj3Var;
                            switch (b8) {
                                case 0:
                                    fj3Var2.n(za8Var3);
                                    e4aVar3.setValue(null);
                                    break;
                                default:
                                    fj3Var2.m(za8Var3);
                                    e4aVar3.setValue(null);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT13);
                }
                et5 et5Var3 = (et5) objT13;
                boolean zI7 = uu5Var2.i(fj3Var) | uu5Var2.i(za8Var2);
                Object objT14 = uu5Var2.T();
                if (zI7 || objT14 == jy1Var) {
                    final byte b8 = 1;
                    objT14 = new et5() { // from class: hj3
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b9 = b8;
                            woi woiVar = woi.a;
                            e4a e4aVar3 = e4aVar;
                            za8 za8Var3 = za8Var2;
                            fj3 fj3Var2 = fj3Var;
                            switch (b9) {
                                case 0:
                                    fj3Var2.n(za8Var3);
                                    e4aVar3.setValue(null);
                                    break;
                                default:
                                    fj3Var2.m(za8Var3);
                                    e4aVar3.setValue(null);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT14);
                }
                uh7.m(str3, et5Var2, et5Var3, (et5) objT14, null, null, null, uu5Var, 48, 112);
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            }
            boolean z = ((yj3) e4aVarB.getValue()).i;
            boolean z2 = ((yj3) e4aVarB.getValue()).f;
            boolean z3 = ((yj3) e4aVarB.getValue()).o;
            boolean z4 = ((yj3) e4aVarB.getValue()).q;
            boolean z5 = ((yj3) e4aVarB.getValue()).r;
            boolean z6 = ((yj3) e4aVarB.getValue()).p;
            x68 x68Var2 = ((yj3) e4aVarB.getValue()).u ? ((yj3) e4aVarB.getValue()).v : x68Var;
            m58 m58Var = ((yj3) e4aVarB.getValue()).w;
            boolean zI8 = uu5Var3.i(fj3Var);
            Object objT15 = uu5Var3.T();
            if (zI8 || objT15 == jy1Var) {
                objT15 = new et5() { // from class: ij3
                    @Override // defpackage.et5
                    public final Object b() {
                        Object value;
                        Object value2;
                        Object value3;
                        Object value4;
                        byte b9 = b5;
                        woi woiVar = woi.a;
                        fj3 fj3Var2 = fj3Var;
                        switch (b9) {
                            case 0:
                                n5g n5gVar = fj3Var2.i;
                                do {
                                    value = n5gVar.getValue();
                                } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553919)));
                                break;
                            case 1:
                                n5g n5gVar2 = fj3Var2.i;
                                do {
                                    value2 = n5gVar2.getValue();
                                } while (!n5gVar2.i(value2, yj3.a((yj3) value2, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553407)));
                                break;
                            case 2:
                                n5g n5gVar3 = fj3Var2.i;
                                do {
                                    value3 = n5gVar3.getValue();
                                } while (!n5gVar3.i(value3, yj3.a((yj3) value3, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33552383)));
                                break;
                            case 3:
                                fj3Var2.l();
                                break;
                            default:
                                fj3Var2.g();
                                n5g n5gVar4 = fj3Var2.i;
                                do {
                                    value4 = n5gVar4.getValue();
                                } while (!n5gVar4.i(value4, yj3.a((yj3) value4, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33551868)));
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var3.t0(objT15);
            }
            et5 et5Var4 = (et5) objT15;
            boolean zI9 = uu5Var3.i(fj3Var);
            Object objT16 = uu5Var3.T();
            if (zI9 || objT16 == jy1Var) {
                final byte b9 = 1;
                objT16 = new gt5() { // from class: gj3
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        byte b10 = b9;
                        woi woiVar = woi.a;
                        fj3 fj3Var2 = fj3Var;
                        switch (b10) {
                            case 0:
                                za8 za8Var3 = (za8) obj;
                                za8Var3.getClass();
                                fj3Var2.p(za8Var3.b);
                                break;
                            default:
                                jg3 jg3Var = (jg3) obj;
                                jg3Var.getClass();
                                fj3Var2.getClass();
                                i53.A(e9e.r(fj3Var2), null, null, new l6((byte) 9, (ja3) null, (Object) fj3Var2, (Object) jg3Var), 3);
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var3.t0(objT16);
            }
            jy1 jy1Var4 = jy1Var;
            jn4.b(z, z2, null, z3, z4, z5, z6, x68Var2, m58Var, null, et5Var4, (gt5) objT16, null, null, uu5Var3, 0, 0, 12804);
            boolean z7 = ((yj3) e4aVarB.getValue()).j != null;
            boolean z8 = ((yj3) e4aVarB.getValue()).g;
            za8 za8Var3 = ((yj3) e4aVarB.getValue()).j;
            boolean z9 = ((yj3) e4aVarB.getValue()).o;
            boolean z10 = ((yj3) e4aVarB.getValue()).q;
            boolean z11 = ((yj3) e4aVarB.getValue()).r;
            boolean z12 = ((yj3) e4aVarB.getValue()).p;
            boolean zI10 = uu5Var3.i(fj3Var);
            Object objT17 = uu5Var3.T();
            if (zI10) {
                jy1Var2 = jy1Var4;
            } else {
                jy1Var2 = jy1Var4;
                if (objT17 == jy1Var2) {
                }
                et5 et5Var5 = (et5) objT17;
                objT = uu5Var3.T();
                if (objT == jy1Var2) {
                    objT = new xd2((byte) 17);
                    uu5Var3.t0(objT);
                }
                gt5 gt5Var3 = (gt5) objT;
                zG = uu5Var3.g(e4aVarB) | uu5Var3.i(fj3Var);
                objT2 = uu5Var3.T();
                if (zG || objT2 == jy1Var2) {
                    objT2 = new ju0((Object) e4aVarB, (Object) fj3Var, (byte) 5);
                    uu5Var3.t0(objT2);
                }
                jy1 jy1Var5 = jy1Var2;
                jn4.b(z7, z8, za8Var3, z9, z10, z11, z12, null, null, null, et5Var5, gt5Var3, (gt5) objT2, null, uu5Var3, 0, 48, 9088);
                za8Var = ((yj3) e4aVarB.getValue()).k;
                if (za8Var == null) {
                    uu5Var3.i0(-1596538410);
                    b2 = 0;
                    uu5Var3.r(false);
                } else {
                    b2 = 0;
                    uu5Var3.i0(-1596538409);
                    String str4 = za8Var.e;
                    boolean z13 = ((yj3) e4aVarB.getValue()).h;
                    zI = uu5Var3.i(fj3Var);
                    objT3 = uu5Var3.T();
                    if (zI || objT3 == jy1Var5) {
                        final byte b10 = 2;
                        objT3 = new et5() { // from class: ij3
                            @Override // defpackage.et5
                            public final Object b() {
                                Object value;
                                Object value2;
                                Object value3;
                                Object value4;
                                byte b11 = b10;
                                woi woiVar = woi.a;
                                fj3 fj3Var2 = fj3Var;
                                switch (b11) {
                                    case 0:
                                        n5g n5gVar = fj3Var2.i;
                                        do {
                                            value = n5gVar.getValue();
                                        } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553919)));
                                        break;
                                    case 1:
                                        n5g n5gVar2 = fj3Var2.i;
                                        do {
                                            value2 = n5gVar2.getValue();
                                        } while (!n5gVar2.i(value2, yj3.a((yj3) value2, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553407)));
                                        break;
                                    case 2:
                                        n5g n5gVar3 = fj3Var2.i;
                                        do {
                                            value3 = n5gVar3.getValue();
                                        } while (!n5gVar3.i(value3, yj3.a((yj3) value3, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33552383)));
                                        break;
                                    case 3:
                                        fj3Var2.l();
                                        break;
                                    default:
                                        fj3Var2.g();
                                        n5g n5gVar4 = fj3Var2.i;
                                        do {
                                            value4 = n5gVar4.getValue();
                                        } while (!n5gVar4.i(value4, yj3.a((yj3) value4, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33551868)));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var3.t0(objT3);
                    }
                    et5 et5Var6 = (et5) objT3;
                    zI2 = uu5Var3.i(fj3Var) | uu5Var3.i(za8Var);
                    objT4 = uu5Var3.T();
                    if (zI2 || objT4 == jy1Var5) {
                        objT4 = new tt(fj3Var, za8Var, (byte) 8);
                        uu5Var3.t0(objT4);
                    }
                    jz1.j(str4, z13, et5Var6, (et5) objT4, null, uu5Var3, 0);
                    uu5Var3.r(false);
                }
            }
            final byte b11 = 1;
            objT17 = new et5() { // from class: ij3
                @Override // defpackage.et5
                public final Object b() {
                    Object value;
                    Object value2;
                    Object value3;
                    Object value4;
                    byte b12 = b11;
                    woi woiVar = woi.a;
                    fj3 fj3Var2 = fj3Var;
                    switch (b12) {
                        case 0:
                            n5g n5gVar = fj3Var2.i;
                            do {
                                value = n5gVar.getValue();
                            } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553919)));
                            break;
                        case 1:
                            n5g n5gVar2 = fj3Var2.i;
                            do {
                                value2 = n5gVar2.getValue();
                            } while (!n5gVar2.i(value2, yj3.a((yj3) value2, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553407)));
                            break;
                        case 2:
                            n5g n5gVar3 = fj3Var2.i;
                            do {
                                value3 = n5gVar3.getValue();
                            } while (!n5gVar3.i(value3, yj3.a((yj3) value3, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33552383)));
                            break;
                        case 3:
                            fj3Var2.l();
                            break;
                        default:
                            fj3Var2.g();
                            n5g n5gVar4 = fj3Var2.i;
                            do {
                                value4 = n5gVar4.getValue();
                            } while (!n5gVar4.i(value4, yj3.a((yj3) value4, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33551868)));
                            break;
                    }
                    return woiVar;
                }
            };
            uu5Var3.t0(objT17);
            et5 et5Var7 = (et5) objT17;
            objT = uu5Var3.T();
            if (objT == jy1Var2) {
                objT = new xd2((byte) 17);
                uu5Var3.t0(objT);
            }
            gt5 gt5Var4 = (gt5) objT;
            zG = uu5Var3.g(e4aVarB) | uu5Var3.i(fj3Var);
            objT2 = uu5Var3.T();
            if (zG) {
                objT2 = new ju0((Object) e4aVarB, (Object) fj3Var, (byte) 5);
                uu5Var3.t0(objT2);
            } else {
                objT2 = new ju0((Object) e4aVarB, (Object) fj3Var, (byte) 5);
                uu5Var3.t0(objT2);
            }
            jy1 jy1Var6 = jy1Var2;
            jn4.b(z7, z8, za8Var3, z9, z10, z11, z12, null, null, null, et5Var7, gt5Var4, (gt5) objT2, null, uu5Var3, 0, 48, 9088);
            za8Var = ((yj3) e4aVarB.getValue()).k;
            if (za8Var == null) {
                uu5Var3.i0(-1596538410);
                b2 = 0;
                uu5Var3.r(false);
            } else {
                b2 = 0;
                uu5Var3.i0(-1596538409);
                String str5 = za8Var.e;
                boolean z14 = ((yj3) e4aVarB.getValue()).h;
                zI = uu5Var3.i(fj3Var);
                objT3 = uu5Var3.T();
                if (zI) {
                    final byte b12 = 2;
                    objT3 = new et5() { // from class: ij3
                        @Override // defpackage.et5
                        public final Object b() {
                            Object value;
                            Object value2;
                            Object value3;
                            Object value4;
                            byte b13 = b12;
                            woi woiVar = woi.a;
                            fj3 fj3Var2 = fj3Var;
                            switch (b13) {
                                case 0:
                                    n5g n5gVar = fj3Var2.i;
                                    do {
                                        value = n5gVar.getValue();
                                    } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553919)));
                                    break;
                                case 1:
                                    n5g n5gVar2 = fj3Var2.i;
                                    do {
                                        value2 = n5gVar2.getValue();
                                    } while (!n5gVar2.i(value2, yj3.a((yj3) value2, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553407)));
                                    break;
                                case 2:
                                    n5g n5gVar3 = fj3Var2.i;
                                    do {
                                        value3 = n5gVar3.getValue();
                                    } while (!n5gVar3.i(value3, yj3.a((yj3) value3, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33552383)));
                                    break;
                                case 3:
                                    fj3Var2.l();
                                    break;
                                default:
                                    fj3Var2.g();
                                    n5g n5gVar4 = fj3Var2.i;
                                    do {
                                        value4 = n5gVar4.getValue();
                                    } while (!n5gVar4.i(value4, yj3.a((yj3) value4, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33551868)));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var3.t0(objT3);
                } else {
                    final byte b13 = 2;
                    objT3 = new et5() { // from class: ij3
                        @Override // defpackage.et5
                        public final Object b() {
                            Object value;
                            Object value2;
                            Object value3;
                            Object value4;
                            byte b14 = b13;
                            woi woiVar = woi.a;
                            fj3 fj3Var2 = fj3Var;
                            switch (b14) {
                                case 0:
                                    n5g n5gVar = fj3Var2.i;
                                    do {
                                        value = n5gVar.getValue();
                                    } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553919)));
                                    break;
                                case 1:
                                    n5g n5gVar2 = fj3Var2.i;
                                    do {
                                        value2 = n5gVar2.getValue();
                                    } while (!n5gVar2.i(value2, yj3.a((yj3) value2, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553407)));
                                    break;
                                case 2:
                                    n5g n5gVar3 = fj3Var2.i;
                                    do {
                                        value3 = n5gVar3.getValue();
                                    } while (!n5gVar3.i(value3, yj3.a((yj3) value3, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33552383)));
                                    break;
                                case 3:
                                    fj3Var2.l();
                                    break;
                                default:
                                    fj3Var2.g();
                                    n5g n5gVar4 = fj3Var2.i;
                                    do {
                                        value4 = n5gVar4.getValue();
                                    } while (!n5gVar4.i(value4, yj3.a((yj3) value4, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33551868)));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var3.t0(objT3);
                }
                et5 et5Var8 = (et5) objT3;
                zI2 = uu5Var3.i(fj3Var) | uu5Var3.i(za8Var);
                objT4 = uu5Var3.T();
                if (zI2) {
                    objT4 = new tt(fj3Var, za8Var, (byte) 8);
                    uu5Var3.t0(objT4);
                } else {
                    objT4 = new tt(fj3Var, za8Var, (byte) 8);
                    uu5Var3.t0(objT4);
                }
                jz1.j(str5, z14, et5Var8, (et5) objT4, null, uu5Var3, 0);
                uu5Var3.r(false);
            }
        } else {
            b2 = 0;
            uu5Var3.b0();
        }
        f0d f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jj3(fj3Var, i, b2);
        }
    }

    public static String b0(int i, int i2, String str) {
        if (i < 0) {
            return qqh.C("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return qqh.C("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        ds.i(bjb.C(i2, "negative size: "));
        return null;
    }

    public static final void c(n6a n6aVar, boolean z, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(1220469155);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(n6aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(et5Var2) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new za7((byte) 25);
                uu5Var.t0(objT);
            }
            et5 et5Var3 = (et5) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new za7((byte) 27);
                uu5Var.t0(objT2);
            }
            int i3 = (i2 & 14) | 3504;
            int i4 = i2 << 9;
            d(n6aVar, false, et5Var3, (et5) objT2, z, et5Var, et5Var2, uu5Var, i3 | (57344 & i4) | (458752 & i4) | (i4 & 3670016));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pi6(n6aVar, z, et5Var, et5Var2, i);
        }
    }

    public static final void d(final n6a n6aVar, final boolean z, final et5 et5Var, final et5 et5Var2, final boolean z2, final et5 et5Var3, final et5 et5Var4, uu5 uu5Var, final int i) {
        int i2;
        final et5 et5Var5;
        et5 et5Var6;
        boolean z3;
        et5 et5Var7;
        et5 et5Var8;
        uu5Var.k0(898330592);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(n6aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            et5Var5 = et5Var;
            i2 |= uu5Var.i(et5Var5) ? 256 : 128;
        } else {
            et5Var5 = et5Var;
        }
        if ((i & 3072) == 0) {
            et5Var6 = et5Var2;
            i2 |= uu5Var.i(et5Var6) ? 2048 : 1024;
        } else {
            et5Var6 = et5Var2;
        }
        if ((i & 24576) == 0) {
            z3 = z2;
            i2 |= uu5Var.h(z3) ? 16384 : 8192;
        } else {
            z3 = z2;
        }
        if ((196608 & i) == 0) {
            et5Var7 = et5Var3;
            i2 |= uu5Var.i(et5Var7) ? 131072 : 65536;
        } else {
            et5Var7 = et5Var3;
        }
        if ((1572864 & i) == 0) {
            et5Var8 = et5Var4;
            i2 |= uu5Var.i(et5Var8) ? 1048576 : 524288;
        } else {
            et5Var8 = et5Var4;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 599187) != 599186)) {
            d6a d6aVarA = sb8.a(uu5Var);
            if (d6aVarA == null) {
                ds.r("No NavigationEventDispatcher was provided via LocalNavigationEventDispatcherOwner");
                return;
            }
            Object navigationEventDispatcher = d6aVarA.getNavigationEventDispatcher();
            int i3 = i2 & 14;
            boolean z4 = i3 == 4;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z4 || objT == jy1Var) {
                objT = new f03((k6a) n6aVar.c.getValue(), new pn6(n6aVar, (byte) 13));
                uu5Var.t0(objT);
            }
            final f03 f03Var = (f03) objT;
            boolean zI = uu5Var.i(f03Var) | ((i2 & 112) == 32) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((57344 & i2) == 16384) | ((458752 & i2) == 131072) | ((i2 & 3670016) == 1048576) | (i3 == 4);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                final et5 et5Var9 = et5Var6;
                final boolean z5 = z3;
                final et5 et5Var10 = et5Var7;
                final et5 et5Var11 = et5Var8;
                objT2 = new et5() { // from class: g6a
                    @Override // defpackage.et5
                    public final Object b() {
                        m6a m6aVar;
                        m6a m6aVar2;
                        f03 f03Var2 = f03Var;
                        boolean z6 = f03Var2.f;
                        boolean z7 = z;
                        if (z6 != z7) {
                            f03Var2.f = z7;
                            c6a c6aVar = f03Var2.g;
                            if (c6aVar != null && (m6aVar2 = c6aVar.d) != null) {
                                m6aVar2.b();
                            }
                        }
                        f03Var2.i = et5Var5;
                        f03Var2.i(z5);
                        f03Var2.j = et5Var10;
                        f03Var2.k = et5Var11;
                        n6a n6aVar2 = n6aVar;
                        k6a k6aVar = (k6a) n6aVar2.c.getValue();
                        List list = (List) n6aVar2.b.getValue();
                        List list2 = (List) n6aVar2.d.getValue();
                        k6aVar.getClass();
                        list.getClass();
                        list2.getClass();
                        f03Var2.a = k6aVar;
                        f03Var2.b = list;
                        f03Var2.c = list2;
                        c6a c6aVar2 = f03Var2.g;
                        if (c6aVar2 != null && (m6aVar = c6aVar2.d) != null) {
                            m6aVar.d(f03Var2);
                        }
                        return woi.a;
                    }
                };
                uu5Var.t0(objT2);
            }
            jn4.p((et5) objT2, uu5Var);
            boolean zI2 = (i3 == 4) | uu5Var.i(f03Var) | uu5Var.i(navigationEventDispatcher);
            Object objT3 = uu5Var.T();
            if (zI2 || objT3 == jy1Var) {
                objT3 = new yh1((Object) n6aVar, (Object) f03Var, navigationEventDispatcher, (byte) 9);
                uu5Var.t0(objT3);
            }
            jn4.c(n6aVar, (gt5) objT3, uu5Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: h6a
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    tl8.d(n6aVar, z, et5Var, et5Var2, z2, et5Var3, et5Var4, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final sr9 e(float f2, float f3) {
        return new sma(f2, f3, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(zs1 zs1Var, y9e y9eVar) {
        Unsafe unsafe;
        long j;
        zs1 zs1Var2 = (zs1) y9eVar.t;
        Throwable thB = null;
        ps1 ps1Var = zs1Var2 instanceof ps1 ? (ps1) zs1Var2 : null;
        if (ps1Var == null) {
            return;
        }
        d2 d2Var = new d2(zs1Var, (byte) 5);
        pi2 pi2Var = (pi2) ps1Var._closedCause;
        if (pi2Var != null) {
            Throwable th = pi2Var.a;
            if (th != 0) {
                if (th instanceof ta3) {
                    thB = ((ta3) th).a();
                } else {
                    thB = th instanceof CancellationException ? v76.b(((CancellationException) th).getMessage(), pi2Var.a) : new si2(th);
                }
            }
            d2Var.j(thB);
            return;
        }
        while (true) {
            Unsafe unsafe2 = gf0.a;
            long j2 = ps1.i;
            d2 d2Var2 = d2Var;
            if (unsafe2.compareAndSwapObject(ps1Var, j2, (Object) null, d2Var2)) {
                pi2 pi2Var2 = (pi2) ps1Var._closedCause;
                if (pi2Var2 != null) {
                    do {
                        unsafe = gf0.a;
                        j = ps1.i;
                        d2 d2Var3 = d2Var2;
                        d2Var2 = d2Var3;
                        if (unsafe.compareAndSwapObject(ps1Var, j, d2Var3, (Object) null)) {
                            Throwable th2 = pi2Var2.a;
                            if (th2 != 0) {
                                if (th2 instanceof ta3) {
                                    thB = ((ta3) th2).a();
                                } else {
                                    thB = th2 instanceof CancellationException ? v76.b(((CancellationException) th2).getMessage(), pi2Var2.a) : new si2(th2);
                                }
                            }
                            d2Var2.j(thB);
                            return;
                        }
                    } while (unsafe.getObjectVolatile(ps1Var, j) == d2Var2);
                    return;
                }
                return;
            }
            if (unsafe2.getObjectVolatile(ps1Var, j2) != null) {
                ds.r("Only one invokeOnClose handler is supported per channel");
                return;
            }
            d2Var = d2Var2;
        }
    }

    public static final boolean g(s5g s5gVar, int i, w2 w2Var, boolean z) {
        boolean z2;
        synchronized (c) {
            int i2 = s5gVar.d;
            if (i2 == i) {
                s5gVar.c = w2Var;
                z2 = true;
                if (z) {
                    s5gVar.e++;
                }
                s5gVar.d = i2 + 1;
            } else {
                z2 = false;
            }
        }
        return z2;
    }

    public static final z2a h(lm7 lm7Var, vm7 vm7Var, p26 p26Var) {
        int iMin;
        w2 w2Var = q(vm7Var.q).c;
        h4a h4aVar = (h4a) p26Var.t;
        int i = 1;
        if (!(h4aVar.u != 0) && w2Var.isEmpty()) {
            return m47.a;
        }
        z2a z2aVar = new z2a();
        if (((h4a) p26Var.t).u != 0) {
            int i2 = h4aVar.u;
            if (i2 == 0) {
                vbd.m("MutableVector is empty.");
                return null;
            }
            Object[] objArr = h4aVar.q;
            int i3 = ((ul7) objArr[0]).a;
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = ((ul7) objArr[i4]).a;
                if (i5 < i3) {
                    i3 = i5;
                }
            }
            if (i3 < 0) {
                m17.a("negative minIndex");
            }
            int i6 = h4aVar.u;
            if (i6 == 0) {
                vbd.m("MutableVector is empty.");
                return null;
            }
            Object[] objArr2 = h4aVar.q;
            int i7 = ((ul7) objArr2[0]).b;
            for (int i8 = 0; i8 < i6; i8++) {
                int i9 = ((ul7) objArr2[i8]).b;
                if (i9 > i7) {
                    i7 = i9;
                }
            }
            iMin = Math.min(i7, lm7Var.b() - 1);
            i = i3;
        } else {
            iMin = 0;
        }
        int size = w2Var.size();
        for (int i10 = 0; i10 < size; i10++) {
            um7 um7Var = (um7) w2Var.get(i10);
            int iU = v7h.U(lm7Var, um7Var.a, um7Var.c);
            if ((i > iU || iU > iMin) && iU >= 0 && iU < lm7Var.b()) {
                z2aVar.a(iU);
            }
        }
        if (i <= iMin) {
            while (true) {
                z2aVar.a(i);
                if (i == iMin) {
                    break;
                }
                i++;
            }
        }
        int i11 = z2aVar.b;
        if (i11 == 0) {
            return z2aVar;
        }
        int[] iArr = z2aVar.a;
        iArr.getClass();
        Arrays.sort(iArr, 0, i11);
        return z2aVar;
    }

    public static final boolean i(Object obj) {
        if (!(obj instanceof dzf)) {
            if ((obj instanceof qt5) && (obj instanceof Serializable)) {
                return false;
            }
            return (obj instanceof Parcelable) || (obj instanceof Serializable) || (obj instanceof Binder) || (obj instanceof Size) || (obj instanceof SizeF) || (obj instanceof SparseArray);
        }
        dzf dzfVar = (dzf) obj;
        fzf fzfVarC = dzfVar.c();
        if (fzfVarC != pp6.H && fzfVarC != ya6.L && fzfVarC != xe8.W) {
            return false;
        }
        Object value = dzfVar.getValue();
        return value == null || i(value);
    }

    public static final long j(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i = inputStream.read(bArr);
        long j = 0;
        while (i >= 0) {
            outputStream.write(bArr, 0, i);
            j += (long) i;
            i = inputStream.read(bArr);
        }
        return j;
    }

    public static final ogd k(Context context, Class cls, String str) {
        if (str == null || xcg.X0(str)) {
            ds.i("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
            return null;
        }
        if (!e77.i(str, ":memory:")) {
            return new ogd(context, cls, str);
        }
        ds.i("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        return null;
    }

    public static final void l(ph4 ph4Var, int i, long j, float f2, float f3) {
        if (i == 1) {
            float f4 = f2 / 2.0f;
            float fIntBitsToFloat = (Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - f4) - f3;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) / 2.0f;
            ph4.X0(ph4Var, j, f4, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), 0.0f, null, 0, 120);
            return;
        }
        float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - f2) - f3;
        float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) - f2) / 2.0f;
        ph4.H0(ph4Var, j, (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), 0.0f, null, 0, 120);
    }

    public static final float m(float f2) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f2)) & 8589934591L) / 3)) + 709952852);
        float f3 = fIntBitsToFloat - ((fIntBitsToFloat - (f2 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f3 - ((f3 - (f2 / (f3 * f3))) * 0.33333334f);
    }

    public static final ns7 n(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            ns7 ns7Var = tag instanceof ns7 ? (ns7) tag : null;
            if (ns7Var != null) {
                return ns7Var;
            }
            Object objC = e77.C(view);
            view = objC instanceof View ? (View) objC : null;
        }
        return null;
    }

    public static final bb9 o(om7 om7Var, int i, long j, h2b h2bVar, long j2, qg1 qg1Var, eh7 eh7Var, int i2, a3a a3aVar) {
        List list;
        Object objA = h2bVar.a(i);
        List list2 = (List) a3aVar.b(i);
        if (list2 != null) {
            list = list2;
        } else {
            List listA = om7Var.a(i);
            int size = listA.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(((sa9) listA.get(i3)).I(j));
            }
            a3aVar.j(i, arrayList);
            list = arrayList;
        }
        return new bb9(i, i2, list, j2, objA, qg1Var, eh7Var);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    public static byte[] p(Context context, String str) {
        MessageDigest messageDigest;
        PackageInfo packageInfoA = ufk.a(context).a(64, str);
        Signature[] signatureArr = packageInfoA.signatures;
        if (signatureArr != null && signatureArr.length == 1) {
            for (int i = 0; i < 2; i++) {
                try {
                    messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest != null) {
                        if (messageDigest != null) {
                            return messageDigest.digest(packageInfoA.signatures[0].toByteArray());
                        }
                    }
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            messageDigest = null;
            if (messageDigest != null) {
                return messageDigest.digest(packageInfoA.signatures[0].toByteArray());
            }
        }
        return null;
    }

    public static final s5g q(kzf kzfVar) {
        s5g s5gVar = kzfVar.q;
        s5gVar.getClass();
        return (s5g) xyf.s(s5gVar, kzfVar);
    }

    public static final int r(kzf kzfVar) {
        s5g s5gVar = kzfVar.q;
        s5gVar.getClass();
        return ((s5g) xyf.g(s5gVar, kzfVar)).e;
    }

    public static final int s(p5e p5eVar, byte b2, int i, int i2) {
        if (i < 0 || i >= p5eVar.b()) {
            ds.g(String.valueOf(i));
            return 0;
        }
        if (i > i2 || i2 > p5eVar.b()) {
            ds.g(String.valueOf(i2));
            return 0;
        }
        int i3 = p5eVar.b;
        byte[] bArr = p5eVar.a;
        while (i < i2) {
            if (bArr[i3 + i] == b2) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final void t(uu5 uu5Var, Integer num) {
        e00 e00Var = akd.z;
        if (uu5Var.T) {
            uu5Var.b(e00Var, num);
        }
    }

    public static final void u(uu5 uu5Var, ut5 ut5Var) {
        ut5Var.getClass();
        bki.h(2, ut5Var);
        ut5Var.p(uu5Var, 1);
    }

    public static final boolean v(String str) {
        String lowerCase;
        Set setF1 = ze0.f1(new String[]{"pro", "vip"});
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        return ql2.E0(setF1, lowerCase);
    }

    public static final float w(float f2, float f3, float f4) {
        return (f4 * f3) + ((1.0f - f4) * f2);
    }

    public static final int x(float f2, int i, int i2) {
        return i + ((int) Math.round(((double) (i2 - i)) * ((double) f2)));
    }

    public static float y(float f2, float[] fArr, float[] fArr2) {
        float f3;
        float f4;
        float f5;
        float fAbs = Math.abs(f2);
        float fSignum = Math.signum(f2);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        int i2 = i - 1;
        float f6 = 0.0f;
        if (i2 >= fArr.length - 1) {
            float f7 = fArr[fArr.length - 1];
            float f8 = fArr2[fArr.length - 1];
            if (f7 == 0.0f) {
                return 0.0f;
            }
            return (f8 / f7) * f2;
        }
        if (i2 == -1) {
            f3 = fArr[0];
            f4 = fArr2[0];
            f5 = 0.0f;
        } else {
            float f9 = fArr[i2];
            f3 = fArr[i];
            f6 = fArr2[i2];
            f4 = fArr2[i];
            f5 = f9;
        }
        return gk7.o(f6, f4, f5, f3, fAbs) * fSignum;
    }

    public static final ea8 z(ea8 ea8Var, int i, xt3 xt3Var) {
        ea8Var.getClass();
        xt3Var.getClass();
        return ia8.b(ea8Var, -i, xt3Var);
    }
}
