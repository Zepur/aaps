package app.aaps.plugins.main.general.overview

import kotlin.random.Random

class WordPlay {

    fun createSentence(bs: Double): String {
        return getSetup(bs)
    }

    fun getSetup(bs: Double): String {
        val transVerb = getTransitiveVerb()
        val transVerb2 = getTransitiveVerb()
        val (adjArticle, adjective) = getAdjective()
        val (badArticle, badAdj) = getBadAdj()
        val badAdj2 = getBadAdj().second
        val (goodAdjArticle, goodAdj) = getGoodAdj()
        val (article, nounSingle) = getNounSingleton()
        val (article2, nounSingle2) = getNounSingleton()
        val articleRandom = listOf(article, "the").random()
        val (verbSingle, nounMulti) = getVerbSingle()
        val linkingVerb = getLinkingVerb()
        val (nameableArticle, nameableNoun) = getNameableNounSingular()
        val (nameableArticle2, nameableNoun2) = getNameableNounSingular()
        val nounPlural = getNoun()
        val nounPlural2 = getNoun()
        val (physicalArticle, physicalNoun) = getPhysicalNounSingle()
        val setup2Adj = listOf("$goodAdjArticle $goodAdj", article).random()
        val setup15Adj1 = listOf("$goodAdjArticle $goodAdj", physicalArticle).random()
        val setup15Adj3 = listOf("$goodAdjArticle $goodAdj", article2).random()
        val scale = Random.nextInt(6, 20).toString()
        return listOf(
            "${getStarterWord()} $adjective $nounPlural $transVerb ${getNoun()}, ${getInterimWord()} $nounPlural2 $transVerb2 $setup2Adj $nounSingle",
            "${getStarterWord()} $adjArticle $adjective $physicalNoun $verbSingle $nounMulti ${getAdverb()}, ${getInterimWord()} $nounPlural $transVerb2 $nounPlural2",
            "$linkingVerb ${getDojective()} about ${getNounAmount()} $adjective $nounPlural",
            "$setup2Adj $nounSingle can turn $nounPlural into ${getNounAmount()} $nounPlural2",
            "$articleRandom $nounSingle is what $nounPlural need in order to $transVerb2 ${getNounAmount()} $nounPlural2",
            "$nameableArticle $nameableNoun $verbSingle no ${getNounSingleton().second}, $nameableArticle2 $nameableNoun2 $verbSingle no ${getNounSingleton().second}",
            "${getReciprStart()} when $article $nounSingle and $article2 $nounSingle2 ${getRecipVerb()}. ${getReaction()}",
            "${getReciprStart()} when ${getNounAmount()} $nounPlural and $article2 $nounSingle2 ${getRecipVerb()}. ${getReaction()}",
            "if you don't want to $linkingVerb ${getBadVerb()}, it ${getModalVerb()} help if you are ${getGoodVerb().second}",
            "just because it's $badAdj to $linkingVerb $goodAdj does not mean it's $goodAdj to $linkingVerb $badAdj",
            "$linkingVerb like $badArticle $badAdj $nounSingle, because $nameableArticle $nameableNoun named ${getFName()} is gonna $transVerb with ${
                getNounAmount().replace(
                    " of",
                    ""
                )
            } of the $goodAdj $nounPlural2 from ${getPlace()}! ${getReaction()}",
            "${getStarterWord()} $adjective $nounPlural can't ${getTransitiveVerb()} ${getNounAmount()} $nounPlural2, ${getInterimWord()} $nameableArticle $nameableNoun will",
            "the plan is simple: we get exactly ${bs.toInt()} $nounPlural, then we ${getTransitiveVerb()} the $nameableNoun. ${getReaction()}",
            "$linkingVerb $adjective, $nameableArticle $nameableNoun is $bs of $scale. ${getReaction()}",
            "$setup15Adj1 $physicalNoun $verbSingle no ${getNounSingleton().second}, $setup15Adj3 $nounSingle2 $verbSingle no ${getNounSingleton().second}",
            "behind every $adjective $nounSingle there is $article2 $nounSingle2 standing behind them",
            getPreMadeStrings(bs),
            "$nounSingle is the only thing more $adjective than $nounPlural",
            "don't be a $bs inch ${getNounSingleton().second} to my $badAdj $nounSingle. or you WILL end up $badArticle $badAdj2 $nounSingle2",
            "$bs? really? $bs?!?! ${getReaction()}",
            setup21(),
            "I saw $goodAdjArticle $goodAdj $nounPlural $transVerb $articleRandom $nounSingle, but they were just trying to $linkingVerb $badAdj. ${getReaction()}",
            "Apparently, ${getNounAmount()} $nounPlural can't $transVerb a $physicalNoun without first ${getAction()}",
            "We watched as ${getNounAmount()} $nounPlural tried to $transVerb $articleRandom $physicalNoun, ${getConsequence()}"
        ).random()
    }

    fun getConsequence(): String {
        val wordList: List<String> = listOf(
            "which led to a city-wide ban on interpretive dance",
            "and now Tuesdays are held on a Wednesday, for safety reasons",
            "which is why you should never trust a mannequin with a secret",
            "resulting in a minor but persistent gravitational anomaly in the immediate area",
            "and everyone involved received a strongly worded email about it",
            "which caused a noticeable drop in the local WiFi speed",
            "and the pigeons have been holding a grudge ever since",
            "which briefly made existentialism a popular spectator sport",
            "and now all the clocks in the building run slightly counter-clockwise",
            "resulting in a formal apology from the laws of physics",
            "and for a brief moment, everyone understood abstract algebra",
            "which is why we can't have nice things"
        )
        return wordList.random()
    }

    fun setup21(): String {
        val mainNoun = getNounSingleton().second
        val sideNoun = getNounSingleton().second
        val adj1 = getAdjective().second
        val (adj2Article, adj2) = getAdjective()
        val action = getAction()
        val location = getPlace()

        return "During the $adj1 $mainNoun incident in ${location}, $adj2Article $adj2 $sideNoun unexpectedly tried ${action}, ${getConsequence()}."
    }

    fun getAction(): String {
        val wordList: List<String> = listOf(
            "misclassifying cloud formations",
            "debugging their own childhood memories",
            "reverse-engineering a sunset",
            "cross-pollinating unrelated metaphors",
            "misplacing entire afternoons",
            "recalibrating their emotional firmware",
            "speed-running their dental hygiene routine",
            "accidentally summoning small bureaucracies",
            "terra-forming houseplants one pot at a time",
            "encrypting compliments before giving them",
            "compressing awkward silences into ZIP files",
            "misinterpreting astronomical events on purpose",
            "soft-locking conversations mid-sentence",
            "rerouting caffeine through questionable channels",
            "benchmarking their social anxiety",
            "defragmenting their priorities",
            "misplacing context in high-traffic situations",
            "stress-testing their own patience",
            "downgrading their expectations manually",
            "rerendering old regrets in higher resolution"
        )
        return wordList.random()
    }

    fun getPreMadeStrings(bs: Double): String {
        val wordList: List<String> = listOf(
            "you know you suck, right? ${getReaction()}",
            "y0, don't be exactly half of a $bs pound Black Forest ${getPhysicalNounSingle().second}."
        )
        return wordList.random()
    }

    fun getLinkingVerb(): String {
        val wordList: List<String> = listOf(
            "be", "feel", "pretend to be", "look", "appear", "become", "stay", "turn", "seem", "sound like someone who is"
        )
        return wordList.random()
    }

    fun getBadAdj(): Pair<String, String> {
        val wordList: List<Pair<String, String>> = listOf(
            Pair("a", "unfriendly"),
            Pair("a", "distant"),
            Pair("a", "weak"),
            Pair("a", "pathetic"),
            Pair("a", "cringe"),
            Pair("a", "disgusting"),
            Pair("a", "rude"),
            Pair("a", "awful"),
            Pair("a", "complicated"),
            Pair("a", "stupid"),
            Pair("a", "dumb"),
            Pair("a", "nasty"),
            Pair("a", "bad"),
            Pair("a", "dreadful"),
            Pair("a", "pointless"),
            Pair("a", "awkward"),
            Pair("a", "deceitful"),
            Pair("a", "hypocritical"),
            Pair("a", "irritating"),
            Pair("a", "reckless"),
            Pair("a", "pessimistic"),
            Pair("a", "unreliable"),
            Pair("a", "vain"),
            Pair("a", "spiteful"),
            Pair("a", "mean"),
            Pair("a", "selfish"),
            Pair("a", "rash")
        )
        return wordList.random()
    }

    fun getGoodAdj(): Pair<String, String> {
        val wordList: List<Pair<String, String>> = listOf(
            Pair("a", "nice"),
            Pair("an", "okay"),
            Pair("a", "cool"),
            Pair("a", "friendly"),
            Pair("an", "elegant"),
            Pair("a", "stylish"),
            Pair("an", "amusing"),
            Pair("a", "fun"),
            Pair("a", "clever"),
            Pair("a", "smart"),
            Pair("a", "brave"),
            Pair("a", "tactful"),
            Pair("a", "regular"),
            Pair("a", "polite"),
            Pair("an", "ordinary"),
            Pair("a", "wise"),
            Pair("a", "wise"),
            Pair("a", "sensible"),
            Pair("a", "cordial"),
            Pair("a", "cute"),
            Pair("a", "charming"),
            Pair("a", "fair")
        )
        return wordList.random()
    }

    fun getBadVerb(): String {
        val wordList: List<String> = listOf(
            "sodomized",
            "abused",
            "taken advantage of",
            "kidnapped",
            "assaulted",
            "beaten",
            "thrown out of a window",
            "murdered",
            "stabbed",
            "hit with a bat",
            "run over",
            "homeless",
            "poor",
            "ugly",
            "ignored",
            "downvoted",
            "overlooked",
            "picked last",
            "eating alone"
        )
        return wordList.random()
    }

    fun getGoodVerb(): Pair<String, String> {
        val wordList: List<Pair<String, String>> = listOf(
            Pair("a", "funny"),
            Pair("a", "friendly"),
            Pair("a", "generous"),
            Pair("a", "rich"),
            Pair("a", "kind"),
            Pair("a", "intelligent"),
            Pair("a", "Norwegian"),
            Pair("a", "not Swedish"),
            Pair("a", "charming"),
            Pair("a", "fast"),
            Pair("a", "agile"),
            Pair("a", "prosperous"),
            Pair("a", "polite"),
            Pair("a", "powerful"),
            Pair("a", "really angry"),
            Pair("a", "clever"),
            Pair("a", "open minded"),
            Pair("a", "a virgin"),
            Pair("a", "in a helicopter"),
            Pair("a", "modest"),
            Pair("a", "loyal"),
            Pair("a", "loving"),
            Pair("a", "#winning"),
            Pair("a", "thoughtful"),
            Pair("a", "a man"),
            Pair("a", "breedable"),
            Pair("a", "polyamorous"),
            Pair("a", "not on reddit"),
            Pair("a", "fertile"),
            Pair("a", "sensual")
        )
        return wordList.random()
    }

    fun getModalVerb(): String {
        val wordList: List<String> = listOf(
            "can",
            "may",
            "must",
            "shall",
            "will",
            "could",
            "might",
            "should",
            "would",
            "have to"
        )
        return wordList.random()
    }

    fun getNounAmount(): String {
        val wordList: List<String> = listOf("two", "three", "five thousand", "too many", "a lot of", "a few", "some", "all")
        return wordList.random()
    }

    fun getReciprStart(): String {
        val wordList: List<String> = listOf(
            "everything turns ${getAdjective().second}", "everything sucks", "nothing works", "no one cares about being ${getAdjective().second}", "no one is safe", "i hate it", "i love it", "${getNoun()} cry", "only birds notice"
        )
        return wordList.random()
    }

    fun getRecipVerb(): String {
        val wordList: List<String> = listOf(
            "argue",
            "break up",
            "coexist",
            "cooperate",
            "crawl over each other",
            "cuddle",
            "date",
            "debate",
            "embrace",
            "entwine",
            "exchange",
            "face off",
            "fall in love",
            "feud",
            "fight",
            "get married",
            "get together",
            "hug",
            "intersect",
            "kiss",
            "marry",
            "meet",
            "reunite",
            "rhyme",
            "sleep together",
            "speak",
            "unite",
            "wed",
            "wrestle",
            "share a meal",
            "conspire",
            "travel to ${getPlace()} together",
            "point at dumb ${getNoun()} and laugh",
            "harmonize",
            "spar",
            "duel",
            "dance"
        )
        return wordList.random()
    }

    fun getReaction(): String {
        val wordlist: List<String> = listOf(
            "disgusting",
            "whoop whoop",
            "that's racist",
            "super duper gay",
            "be warned",
            "wait what?!",
            "shit that's so real",
            " - michael scott",
            "fun times",
            "well job",
            "more at 18",
            "get it?!",
            "toodles",
            "tell your friends",
            "streets ahead",
            "it is spoken", "get fucking blasted", "get recked, nerd", "pathetic"
        )
        return wordlist.random()
    }

    fun getPhysicalNounSingle(): Pair<String, String> {
        val worldList: List<Pair<String, String>> = listOf(
            Pair("a", "mannequin"),
            Pair("a", "snowblower"),
            Pair("an", "anchor"),
            Pair("a", "wheelbarrow"),
            Pair("a", "traffic cone"),
            Pair("a", "typewriter"),
            Pair("a", "coat rack"),
            Pair("a", "driftwood log"),
            Pair("a", "birdcage"),
            Pair("a", "fire extinguisher"),
            Pair("a", "garden gnome"),
            Pair("an", "accordion"),
            Pair("a", "lava lamp"),
            Pair("a", "step ladder"),
            Pair("a", "crowbar"),
            Pair("a", "marble bust"),
            Pair("a", "suitcase"),
            Pair("a", "disco ball"),
            Pair("a", "stained-glass window panel"),
            Pair("a", "terrarium"),
            Pair("a", "wooden crate"),
            Pair("a", "helmet"),
            Pair("a", "pogo stick"),
            Pair("a", "porcelain mask"),
            Pair("a", "barrel"),
            Pair("a", "samovar"),
            Pair("a", "hookah"),
            Pair("a", "paper shredder"),
            Pair("a", "rubber chicken"),
            Pair("a", "megaphone"),
            Pair("a", "taxidermied fox"),
            Pair("a", "porcelain doll"),
            Pair("a", "jar of preserved eyeballs"),
            Pair("a", "music box"),
            Pair("a", "marionette"),
            Pair("a", "wheel of brie"),
            Pair("a", "jar of pickled beets"),
            Pair("a", "bag of dried anchovies"),
            Pair("a", "roasted chestnuts"),
            Pair("a", "loaf of sourdough")
        )
        return worldList.random()
    }

    fun getNounSingleton(): Pair<String, String> {
        val wordList: List<Pair<String, String>> = listOf(
            Pair("a", "perspective"),
            Pair("an", "elephant"),
            Pair("a", "government"),
            Pair("a", "thing"),
            Pair("a", "femininity"),
            Pair("a", "perversion"),
            Pair("a", "kick"),
            Pair("some", "cocaine"),
            Pair("a", "cruelty"),
            Pair("an", "armageddon"),
            Pair("a", "gamble"),
            Pair("a", "slut"),
            Pair("a", "journalist"),
            Pair("a", "liar"),
            Pair("a", "nerd"),
            Pair("an", "opinion"),
            Pair("an", "onion"),
            Pair("a", "plate"),
            Pair("an", "opposition"),
            Pair("a", "bear"),
            Pair("a", "fish"),
            Pair("a", "freak"),
            Pair("a", "human"),
            Pair("a", "girl"),
            Pair("a", "man"),
            Pair("a", "boy"),
            Pair("a", "developer"),
            Pair("a", "bird"),
            Pair("a", "woman"),
            Pair("an", "alien"),
            Pair("a", "lady"),
            Pair("a", "cat"),
            Pair("a", "monster"),
            Pair("a", "tail"),
            Pair("a", "beer"),
            Pair("a", "tiger"),
            Pair("a", "fucker"),
            Pair("a", "reject"),
            Pair("a", "gym-bro"),
            Pair("a", "salmon"),
            Pair("a", "line"),
            Pair("a", "marjiuana"),
            Pair("a", "drug"),
            Pair("a", "friend"),
            Pair("an", "enemy"),
            Pair("a", "weapon"),
            Pair("a", "movie"),
            Pair("a", "turtle"),
            Pair("a", "hat"),
            Pair("a", "washing machine"),
            Pair("a", "waterbed"),
            Pair("a", "wall"),
            Pair("a", "house"),
            Pair("a", "stone"),
            Pair("a", "rock"),
            Pair("a", "diamond"),
            Pair("an", "elbow"),
            Pair("a", "caterpillar"),
            Pair("a", "thunderstorm"),
            Pair("a", "monk"),
            Pair("a", "sandcastle"),
            Pair("a", "toothbrush"),
            Pair("a", "piano"),
            Pair("an", "eyebrow"),
            Pair("a", "volcano"),
            Pair("a", "refrigerator"),
            Pair("an", "experiment"),
            Pair("an", "otter"),
            Pair("a", "shadow"),
            Pair("a", "moonlight"),
            Pair("a", "breast"),
            Pair("a", "chest"),
            Pair("a", "breasticle"),
            Pair("a", "testicle"),
            Pair("a", "nail"),
            Pair("an", "inner monologue"),
            Pair("a", "freak"),
            Pair("a", "bubble-butt")
        )
        return wordList.random()
    }

    fun getDojective(): String {
        val wordList: List<String> = listOf(
            "jolly", "joyous", "happy", "concerned", "fearful", "angry", "upset", "outraged", "resourceful"
        )
        return wordList.random()
    }

    fun getStarterWord(): String {
        val wordList: List<String> = listOf(
            "Breaking news!", "This just in:", "Did you know", "For the first time ever,", "And now,", "Well...", "Here's a secret for you:", "Have you noticed that"
        )
        return wordList.random()
    }

    fun getInterimWord(): String {
        val wordList: List<String> = listOf(
            "so", "but", "and", "therefore", "and for that reason", "yet", "meanwhile", "unfortunately", "however", "at the same time"
        )
        return wordList.random()
    }

    fun getNoun(): String {
        val wordList: List<String> = listOf(
            "perspectives",
            "elephants",
            "governments",
            "things",
            "femininities",
            "perversions",
            "kicks",
            "lines of cocaine",
            "cruelties",
            "armageddons",
            "gambles",
            "lesbians",
            "journalists",
            "liars",
            "nerds",
            "opinions",
            "onions",
            "plates",
            "oppositions",
            "bears",
            "fish",
            "humans",
            "girls",
            "men",
            "boys",
            "developers",
            "birds",
            "women",
            "freaks",
            "people",
            "milfs",
            "aliens",
            "ladies",
            "cats",
            "monsters",
            "tails",
            "beer",
            "tigers",
            "fuckers",
            "rejects",
            "gym-bros",
            "salmons",
            "lines",
            "marjiuanas",
            "drugs",
            "friends",
            "enemies",
            "weapons",
            "movies",
            "turtles",
            "hats",
            "washing machines",
            "waterbeds",
            "walls",
            "houses",
            "stones",
            "rocks",
            "elbows",
            "caterpillars",
            "thunderstorms",
            "monks",
            "sandcastles",
            "toothbrushes",
            "pianos",
            "eyebrows",
            "volcanoes",
            "refrigerators",
            "experiments",
            "otters",
            "shadows",
            "moonlights",
            "breasts",
            "chests",
            "breasticles",
            "testicles",
            "nails",
            "inner monologues",
            "freaks",
            "bubble-butts"
        )
        return wordList.random()
    }

    fun getPlace(): String {
        val wordList: List<String> = listOf(
            "the basement of an abandoned mall",
            "rural Japan",
            "New Orleans",
            "chinatown",
            "the center of a corn maze",
            "a 1980s Toys'R'Us",
            "the Titanic wreckage",
            "the Australian outback",
            "the foster care system",
            "a haunted mansion",
            "jail",
            "prison",
            "the royal casle",
            "1700th century Mongolia",
            "1984",
            "La Paz",
            "Konsul Lorcks gate 7"
        )
        return wordList.random()
    }

    fun getNameableNounSingular(): Pair<String, String> {
        val wordList: List<Pair<String, String>> = listOf(
            Pair("a", "pet gecko"),
            Pair("an", "elephant"),
            Pair("a", "thing"),
            Pair("a", "perversion"),
            Pair("a", "lesbian"),
            Pair("a", "journalist"),
            Pair("a", "liar"),
            Pair("a", "nerd"),
            Pair("an", "onion"),
            Pair("a", "bear"),
            Pair("a", "fish"),
            Pair("a", "human"),
            Pair("a", "girl"),
            Pair("a", "man"),
            Pair("a", "boy"),
            Pair("a", "developer"),
            Pair("a", "bird"),
            Pair("a", "woman"),
            Pair("a", "freak"),
            Pair("a", "person"),
            Pair("a", "milf"),
            Pair("an", "alien"),
            Pair("a", "lady"),
            Pair("a", "cat"),
            Pair("a", "monster"),
            Pair("a", "tiger"),
            Pair("a", "fucker"),
            Pair("a", "reject"),
            Pair("a", "gym-bro"),
            Pair("a", "salmon"),
            Pair("a", "friend"),
            Pair("an", "enemy"),
            Pair("a", "turtle"),
            Pair("a", "caterpillar"),
            Pair("a", "monk"),
            Pair("an", "otter"),
            Pair("a", "shadow"),
            Pair("the", "Batman"),
            Pair("a", "freak"),
            Pair("an", "AI assistant"),
            Pair("a", "ghost"),
            Pair("a", "vampire"),
            Pair("a", "doll")
        )
        return wordList.random()
    }

    fun getFName(): String {
        val wordList: List<String> = listOf(
            "Lisa", "Amanda", "Angela", "Eustace", "Bryightnleigh", "Petrovka", "Haley", "Monica", "Annie", "Britta"
        )
        return wordList.random()
    }

    fun getTransitiveVerb(): String {
        val wordList: List<String> = listOf(
            "shift",
            "chase",
            "opt for",
            "pursue",
            "observe",
            "mock",
            "generate",
            "copy",
            "curl",
            "comfort",
            "purchase",
            "meet",
            "rebuild",
            "support",
            "plead with",
            "multiply",
            "pop",
            "give",
            "exclude",
            "drive",
            "question",
            "dictate",
            "associate",
            "tend to",
            "admire",
            "argue with",
            "borrow from",
            "salute",
            "feed",
            "activate",
            "summon dead",
            "decommission",
            "slay",
            "listen to",
            "jump around",
            "reclassify",
            "applaud",
            "date",
            "try to kiss",
            "kidnap",
            "eat",
            "dream about", "audit", "subpoena"
        )
        return wordList.random()
    }

    fun getVerbSingle(): Pair<String, String> {
        val wordList: List<Pair<String, String>> = listOf(
            Pair("slays", getAdjective().second + " " + getNoun()),
            Pair("dwells on", getAdjective().second + " " + getNoun()),
            Pair("listens to", getAdjective().second + " " + getNoun()),
            Pair("summons", getNoun()),
            Pair("jumps around", getNoun()),
            Pair("decommissions", getAdjective().second + " " + getNoun()),
            Pair("applauds", getAdjective().second + " " + getNoun()),
            Pair("dates", getNoun()),
            Pair("runs", ""),
            Pair("moves", ""),
            Pair("reclassifies", getNoun()),
            Pair("leaves", ""),
            Pair("shoves", ""),
            Pair("helps", ""),
            Pair("tries to kiss", getAdjective().second + " " + getNoun()),
            Pair("kidnaps", getNoun()),
            Pair("eats", getAdjective().second + " " + getNoun()),
            Pair("dreams about", getNoun())
        )
        return wordList.random()
    }

    fun getAdverb(): String {
        val wordList: List<String> = listOf(
            "abruptly",
            "angrily", "accordingly",
            "additionally",
            "begrudgingly",
            "briefly",
            "sloppily",
            "while high",
            "certainly", "like a champ", "for the first time", "under duress", "willingly",
            "conversely",
            "finally",
            "well",
            "slowly",
            "tonight",
            "badly",
            "lately",
            "sweetly",
            "finally",
            "every Friday",
            "soon",
            "so damn fast",
            "passionately"
        )
        return wordList.random()
    }

    fun getAdjective(): Pair<String, String> {
        val wordList: List<Pair<String, String>> = listOf(
            Pair("an", "attractive"),
            Pair("a", "bald"),
            Pair("a", "beautiful"),
            Pair("a", "gay"),
            Pair("an", "inbred"),
            Pair("a", "chubby"),
            Pair("a", "clean"),
            Pair("a", "complex"),
            Pair("a", "dazzling"),
            Pair("a", "drab"),
            Pair("an", "elegant"),
            Pair("a", "fancy"),
            Pair("a", "fit"),
            Pair("a", "sussy"),
            Pair("a", "flabby"),
            Pair("a", "glamorous"),
            Pair("a", "gorgeous"),
            Pair("a", "handsome"),
            Pair("an", "unlucky"),
            Pair("a", "homeless"),
            Pair("a", "long"),
            Pair("a", "magnificent"),
            Pair("a", "muscular"),
            Pair("a", "plain"),
            Pair("a", "plump"),
            Pair("a", "quaint"),
            Pair("a", "scruffy"),
            Pair("a", "shapely"),
            Pair("a", "resourceful"),
            Pair("a", "short"),
            Pair("a", "skinny"),
            Pair("a", "stocky"),
            Pair("an", "ugly"),
            Pair("an", "unkempt"),
            Pair("an", "unsightly"),
            Pair("an", "ashy"),
            Pair("an", "icy"),
            Pair("a", "mango-colored"),
            Pair("a", "fish-textured"),
            Pair("a", "white"),
            Pair("an", "alive"),
            Pair("a", "better"),
            Pair("a", "careful"),
            Pair("a", "clever"),
            Pair("a", "dead"),
            Pair("an", "easy"),
            Pair("a", "famous"),
            Pair("a", "gifted"),
            Pair("a", "hallowed"),
            Pair("a", "helpful"),
            Pair("an", "important"),
            Pair("an", "inexpensive"),
            Pair("a", "mealy"),
            Pair("a", "mushy"),
            Pair("an", "odd"),
            Pair("a", "poor"),
            Pair("a", "powerful"),
            Pair("a", "rich"),
            Pair("a", "shy"),
            Pair("a", "tender"),
            Pair("an", "unimportant"),
            Pair("an", "uninterested"),
            Pair("a", "vast"),
            Pair("a", "wrong"),
            Pair("a", "radiant"),
            Pair("a", "ragged"),
            Pair("a", "fractured"),
            Pair("a", "brilliant"),
            Pair("a", "greasy"),
            Pair("an", "ominous"),
            Pair("a", "nebulous"),
            Pair("a", "salty")
        )
        return wordList.random()
    }

}