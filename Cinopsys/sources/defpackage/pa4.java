package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pa4 {
    public static final List a = bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO Max", "Max", "HBO", "Hulu", "Peacock", "Paramount+", "Crunchyroll", "NBC", "ABC", "CBS", "FOX", "The CW", "FX", "AMC", "Showtime", "Starz", "USA Network", "TNT", "TBS", "Syfy", "Adult Swim", "Comedy Central", "MTV", "Cartoon Network", "Nickelodeon", "Discovery", "History", "A&E", "Lifetime", "Bravo", "E!", "Freeform", "National Geographic", "BBC One", "BBC Two", "BBC Three", "BBC America", "ITV", "Channel 4", "Sky Atlantic", "BritBox");
    public static final List b;
    public static final List c;
    public static final LinkedHashMap d;
    public static final LinkedHashMap e;
    public static final LinkedHashMap f;

    static {
        List listO = bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO", "HBO Max", "Crunchyroll", "SkyShowtime", "Viaplay");
        b = bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO", "HBO Max", "Paramount+", "Crunchyroll", "Vix+", "STAR+", "Las Estrellas", "Telemundo", "Univision", "Caracol TV", "RCN", "Telefe", "eltrece", "Discovery", "History", "Cartoon Network", "Nickelodeon", "Disney Channel");
        Map mapS = jk8.S(new k3b("US", bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO", "HBO Max", "Max", "Hulu", "Peacock", "Paramount+", "Crunchyroll", "ABC", "NBC", "CBS", "FOX", "The CW", "FX", "AMC", "Showtime", "Starz", "USA Network", "TNT", "TBS", "Syfy", "Adult Swim", "Comedy Central", "Cartoon Network", "Nickelodeon", "Disney Channel", "Discovery", "History", "National Geographic", "A&E", "PBS", "HGTV", "Bravo", "MTV", "Lifetime")), new k3b("CA", bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO", "Paramount+", "Crunchyroll", "CraveTV", "BritBox", "CBC Television", "CTV", "Global TV", "City", "ICI Radio-Canada Télé", "Showcase", "YTV", "Teletoon", "Treehouse TV", "Family Channel", "Discovery", "Investigation Discovery", "History", "Food Network", "Nickelodeon", "Cartoon Network", "Adult Swim", "USA Network", "Smithsonian Channel", "Viceland", "OWN")), new k3b("GB", bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO", "HBO Max", "Paramount+", "Crunchyroll", "BritBox", "BBC One", "BBC Two", "BBC Three", "BBC Four", "BBC iPlayer", "CBBC", "ITV", "ITV2", "ITVX", "Channel 4", "E4", "All 4", "Channel 5", "Sky Atlantic", "Sky One", "Sky Max", "Sky Showcase", "Dave", "Comedy Central", "Nickelodeon", "Cartoon Network", "Discovery", "History")), new k3b("IE", bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO", "HBO Max", "Paramount+", "Crunchyroll", "RTÉ One", "RTÉ2", "TV3", "TG4", "BBC One", "BBC Two", "ITV", "Channel 4", "Sky Atlantic", "Sky One")), new k3b("AU", bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO", "HBO Max", "Paramount+", "Crunchyroll", "Stan", "BritBox", "ABC", "SBS", "Nine Network", "Seven Network", "Network Ten", "7mate", "ABC Me", "ABC iview", "SBS On Demand", "Showcase", "Nickelodeon", "Cartoon Network", "Disney Channel", "History", "A&E", "Crime + Investigation")), new k3b("NZ", bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO", "HBO Max", "Crunchyroll", "TVNZ 1", "TVNZ 2", "TVNZ OnDemand", "TV3", "TV One")), new k3b("IN", bn1.O("Netflix", "Amazon", "JioHotstar", "Hotstar", "JioCinema", "Apple TV+", "HBO", "Crunchyroll", "ZEE5", "Sony Liv", "Amazon MX Player", "MX Player", "Amazon miniTV", "TVFPlay ", "ALTBalaji", "Viu", "hoichoi", "ETV Win", "StarPlus", "Colors", "Sony Entertainment Television", "Discovery", "Nickelodeon")), new k3b("DE", bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO", "HBO Max", "Paramount+", "Crunchyroll", "joyn", "RTL+", "MagentaTV", "ARD", "ZDF", "ZDFneo", "Arte", "RTL", "RTL II", "VOX", "ProSieben", "SAT.1", "Sky 1", "KiKa", "DMAX", "Comedy Central", "Nickelodeon", "Syfy")), new k3b("FR", bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO", "HBO Max", "Paramount+", "Crunchyroll", "Canal+", "OCS", "TF1", "TF1+", "France 2", "France 3", "France 4", "France 5", "France.tv", "M6", "Arte ", "W9", "TMC", "TFX", "Gulli", "Comedy Central", "Adult Swim")), new k3b("ES", bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO", "HBO Max", "Crunchyroll", "SkyShowtime", "Movistar Plus+", "Atresplayer Premium", "Filmin", "La 1", "La 2", "Antena 3", "Telecinco", "Cuatro", "laSexta", "TV3", "RTVE Play", "mitele", "Comedy Central", "Cartoon Network")), new k3b("IT", bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO", "HBO Max", "Paramount+", "Crunchyroll", "Now", "RaiPlay", "Mediaset Infinity", "Sky Atlantic", "Sky Uno", "Sky Italia", "Sky Cinema", "Sky Documentaries", "Rai 1", "Rai 2", "Rai 3", "Canale 5", "Italia 1", "La7", "TV8", "NOVE", "Real Time", "DMAX", "Discovery+", "Paramount Network")), new k3b("NL", bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO", "HBO Max", "Crunchyroll", "SkyShowtime", "Viaplay", "Videoland", "NPO 1", "NPO 2", "NPO 3", "RTL 4", "RTL 5", "SBS6", "Net5", "Veronica", "BNNVARA", "AVROTROS", "VPRO", "Spike", "Nickelodeon", "Disney Channel", "National Geographic", "TLC")), new k3b("SE", ql2.f1(listO, bn1.O("SVT", "SVT1", "SVT Play", "TV3", "TV4", "Kanal 5", "TV8", "Sjuan", "TV4 Play", "C More", "C More First", "discovery+"))), new k3b("NO", ql2.f1(listO, bn1.O("NRK", "NRK1", "NRK TV", "NRK3", "NRK Super", "TV 2", "TV2 Sumo", "TV2 Play", "TVNorge", "TV3", "discovery+"))), new k3b("DK", ql2.f1(listO, bn1.O("DR1", "DR2", "DRTV", "TV 2", "TV 2 Zulu", "TV3", "Kanal 5", "C More", "discovery+"))), new k3b("FI", ql2.f1(listO, bn1.O("Yle TV1", "Yle Areena", "MTV3", "Ruutu", "C More Finland", "Elisa Viihde", "TV5", "discovery+"))), new k3b("PL", bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO", "HBO Max", "Crunchyroll", "SkyShowtime", "Player", "TVP VOD", "TVN", "TVN 7", "TVP1", "TVP2", "TVP", "Polsat", "Canal+ Poland", "TV4", "PLANETE+", "Discovery Channel")), new k3b("TR", bn1.O("Netflix", "Amazon", "Disney+", "HBO", "HBO Max", "Crunchyroll", "BluTV", "Exxen", "Gain", "puhutv", "tabii", "beIN Connect", "atv", "Kanal D", "Star TV", "Show TV", "FOX", "TRT 1", "TV8", "Now", "Kanal 7", "DMAX", "TLC", "Disney Channel", "Cartoon Network")), new k3b("JP", bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "Hulu", "U-NEXT", "AbemaTV", "Crunchyroll", "WOWOW Prime", "NHK", "NHK Educational TV", "NTV", "TBS", "Fuji TV", "tv asahi", "TV Tokyo", "Tokyo MX", "AT-X", "BS11", "MBS", "YTV", "TV Osaka", "TV Aichi", "CBC")), new k3b("KR", bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "Coupang Play", "TVING", "wavve", "watcha", "Crunchyroll", "tvN", "JTBC", "SBS", "KBS2", "KBS1", "MBC", "ENA", "OCN", "Mnet", "Channel A", "MBN", "TV Chosun", "Kakao TV")), new k3b("BR", bn1.O("Netflix", "Amazon", "Disney+", "Apple TV+", "HBO", "HBO Max", "Paramount+", "Crunchyroll", "Globoplay", "Rede Globo", "RecordTV", "Sistema Brasileiro de Televisão", "Band", "Multishow", "GNT", "TV Cultura", "HBO Brasil", "Discovery", "History", "Cartoon Network", "Nickelodeon")));
        List listO2 = bn1.O("MX", "CO", "CL", "PE", "AR", "EC", "VE", "UY");
        int iQ = kk8.Q(rl2.t0(listO2, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Object obj : listO2) {
            linkedHashMap.put(obj, b);
        }
        LinkedHashMap linkedHashMapW = jk8.W(mapS, linkedHashMap);
        c = bn1.O("Tokyo MX", "AT-X", "TV Tokyo", "BS11", "TBS (JP)", "Fuji TV", "MBS", "TV Asahi", "Nippon TV", "Netflix", "tvk", "Animax", "YTV (JP)", "BS-TBS", "NHK Educational TV", "BS Fuji", "AbemaTV", "Kids Station", "Bandai Channel", "Disney+", "NHK", "Prime Video", "Adult Swim", "Crunchyroll", "Bilibili", "d Anime Store", "U-NEXT", "BS Asahi", "Hulu Japan", "WeTV");
        d = c(a);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kk8.Q(linkedHashMapW.size()));
        for (Map.Entry entry : linkedHashMapW.entrySet()) {
            linkedHashMap2.put(entry.getKey(), c((List) entry.getValue()));
        }
        e = linkedHashMap2;
        f = c(c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public static final ArrayList a(mx6 mx6Var, String str, boolean z, mx6 mx6Var2) {
        Map map;
        if (z) {
            map = f;
        } else if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            map = (Map) e.get(upperCase);
            if (map == null) {
                map = d;
            }
        } else {
            map = d;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : mx6Var) {
            if (map.containsKey(((oa4) obj).b)) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            if (hashSet.add(((oa4) obj2).b)) {
                arrayList2.add(obj2);
            }
        }
        List listN1 = ql2.n1(arrayList2, new s7(map, (byte) 7));
        HashSet hashSet2 = new HashSet();
        Iterator it = listN1.iterator();
        while (it.hasNext()) {
            hashSet2.add(Integer.valueOf(((oa4) it.next()).a));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : mx6Var) {
            oa4 oa4Var = (oa4) obj3;
            if (mx6Var2.contains(Integer.valueOf(oa4Var.a)) && !hashSet2.contains(Integer.valueOf(oa4Var.a))) {
                arrayList3.add(obj3);
            }
        }
        HashSet hashSet3 = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj4 = arrayList3.get(i);
            i++;
            if (hashSet3.add(Integer.valueOf(((oa4) obj4).a))) {
                arrayList4.add(obj4);
            }
        }
        return ql2.f1(arrayList4, listN1);
    }

    public static final List b(List list, List list2) {
        Object next;
        list.getClass();
        list2.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (e77.i(((oa4) obj).b, "Amazon Prime Video")) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            hashSet.add(Integer.valueOf(((oa4) obj2).a));
        }
        if (list.isEmpty()) {
            return list;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (hashSet.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                Iterator it2 = list2.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!e77.i(((oa4) next).b, "Amazon"));
                oa4 oa4Var = (oa4) next;
                if (oa4Var == null) {
                    return list;
                }
                int i2 = oa4Var.a;
                ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    int iIntValue = ((Number) it3.next()).intValue();
                    if (hashSet.contains(Integer.valueOf(iIntValue))) {
                        iIntValue = i2;
                    }
                    arrayList2.add(Integer.valueOf(iIntValue));
                }
                return ql2.F0(arrayList2);
            }
        }
        return list;
    }

    public static final LinkedHashMap c(List list) {
        nz6 nz6VarE1 = ql2.E1(list);
        int iQ = kk8.Q(rl2.t0(nz6VarE1, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        Iterator it = nz6VarE1.iterator();
        while (true) {
            oz6 oz6Var = (oz6) it;
            if (!oz6Var.u.hasNext()) {
                return linkedHashMap;
            }
            mz6 mz6Var = (mz6) oz6Var.next();
            linkedHashMap.put((String) mz6Var.b, Integer.valueOf(mz6Var.a));
        }
    }
}
