package app.aaps.plugins.main.general.overview

class WordPlay {

        fun createSentence(bs: Double): String {
            val transVerb = getTransitiveVerb()
            val transVerb2 = getTransitiveVerb()
            val badAdj = getBadAdj()
            val goodAdj = getGoodAdj()
            val (article, nounSingle) = getNounSingleton()
            val (article2, nounSingle2) = getNounSingleton()
            val articleRandom = listOf(article, "the").random()
            val (verbSingle, nounMulti) = getVerbSingle()
            val linkingVerb = getLinkingVerb()
            val (nameableArticle, nameableNoun) = getNameableNounSingular()
            val setup1 = "${getStarterWord()} ${getAdjective()} ${getNoun()} $transVerb, ${getInterimWord()} ${getNoun()} $transVerb2"
            val setup2 = "${getStarterWord()} $articleRandom ${getAdjective()} $nounSingle ${getAdverb()} $verbSingle$nounMulti, ${getInterimWord()} ${getNoun()} $transVerb2"
            val setup3 = "$linkingVerb ${getDojective()} about ${getAdjective()} ${getNoun()}"
            val setup4 = "$articleRandom $nounSingle can turn ${getNoun()} into ${getNounAmount()} ${getNoun()}"
            val setup5 = "$articleRandom $nounSingle is what ${getNoun()} need in order to $transVerb2 ${getNounAmount()} ${getNoun()}"
            val setup6 = "$nounSingle ${verbSingle.trim()} no ${getNounSingleton().second}, ${getNounSingleton().second} ${verbSingle.trim()} no ${getNounSingleton().second}"
            val setup7 = "${getReciprStart()} when $article $nounSingle and $article2 $nounSingle2 ${getRecipVerb()}. ${getReaction()}"
            val setup8 = "${getReciprStart()} when ${getNounAmount()} ${getNoun()} and $article2 $nounSingle2 ${getRecipVerb()}. ${getReaction()}"
            val setup9 = "if you don't want to $linkingVerb ${getBadVerb()}, it ${getModalVerb()} help if you are ${getGoodVerb()}"
            val setup10 = "just because it's $badAdj to $linkingVerb $goodAdj does not mean it's $goodAdj to $linkingVerb $badAdj"
            val setup11 = "$linkingVerb $badAdj, because $nameableArticle $nameableNoun named ${getFName()} is gonna $transVerb with ${getNounAmount().replace(" of", "")} of the $goodAdj ${getNoun()} from ${getPlace()}! ${getReaction()}"
            val setup12 = "${getStarterWord()} ${getAdjective()} ${getNoun()} can't ${getTransitiveVerb()} ${getNounAmount()} ${getNoun()}, ${getInterimWord()} $nameableArticle $nameableNoun will"
            val setup13 = "the plan is simple: we get exactly $bs ${getNoun()}, then we ${getTransitiveVerb()} the $nameableNoun. ${getReaction()}"
            val setup14 = "${getLinkingVerb()} ${getAdjective()}, $nameableArticle $nameableNoun is $bs on a scale. ${getReaction()}"
            // return listOf(setup1, setup2, setup3, setup4, setup5, setup6, setup7, setup8, setup9, setup10, setup11, setup12, setup13, setup14).random()
            return listOf(setup2).random()
        }

    fun getLinkingVerb(): String {
        val wordList: List<String> = listOf(
            "be", "feel", "pretend to be", "look", "appear", "become", "stay", "turn", "seem"
        )
        return wordList.random()
    }

    fun getBadAdj(): String {
        val wordList: List<String> = listOf(
            "unfriendly",
            "distant",
            "weak",
            "pathetic",
            "cringe",
            "disgusting",
            "rude",
            "awful",
            "complicated",
            "stupid",
            "dumb",
            "nasty",
            "bad",
            "dreadful",
            "pointless",
            "awkward",
            "deceitful",
            "hypocritical",
            "irritating",
            "reckless",
            "pessimistic",
            "unreliable",
            "vain",
            "spiteful",
            "mean",
            "selfish",
            "rash"
        )
        return wordList.random()
    }
    fun getGoodAdj(): String {
        val wordList: List<String> = listOf(
            "nice",
            "okay",
            "cool",
            "friendly",
            "elegant",
            "stylish",
            "amusing",
            "fun",
            "clever",
            "smart",
            "brave",
            "tactful",
            "regular",
            "polite",
            "ordinary",
            "wise",
            "wise",
            "sensible",
            "cordial",
            "cute",
            "charming",
            "fair"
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

    fun getGoodVerb(): String {
        val wordList: List<String> = listOf(
            "funny",
            "friendly",
            "generous",
            "rich",
            "kind",
            "intelligent",
            "Norwegian",
            "not Swedish",
            "charming",
            "fast",
            "agile",
            "prosperous",
            "polite",
            "powerful",
            "really angry",
            "clever",
            "open minded",
            "a virgin",
            "in a helicopter",
            "modest",
            "loyal",
            "loving",
            "#winning",
            "thoughtful",
            "a man",
            "breedable",
            "polyamorous",
            "not on reddit",
            "fertile"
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
            "everything turns ${getAdjective()}", "everything sucks", "nothing works", "no one cares about being ${getAdjective()}", "no one is safe", "i hate it", "i love it", "${getNoun()} cry", "only birds notice"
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
            "wrestle"
        )
        return wordList.random()
    }

    fun getReaction(): String {
        val wordlist: List<String> = listOf(
            "disgusting", "whoop whoop", "that's racist", "super duper gay", "be warned", "wait what?!", "shit that's so real", " - michael scott", "fun times", "well job", "more at 18", "get it?!", "toodles", "tell your friends", "streets ahead"
        )
        return wordlist.random()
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
            Pair("a", "lesbian"),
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
            "Breaking news!", "This just in:", "Did you know", "For the first time ever,", "And now,", "Well...", "", "Have you noticed that"
        )
        return wordList.random()
    }

    fun getInterimWord(): String {
        val wordList: List<String> = listOf(
            "so", "but", "and", "therefore", "hence", "how", "yet", "unfortunately", "however"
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
            "Lisa", "Amanda", "Angela", "Eustace", "Bryightnleigh", "Petrovka", "Haley", "Monica", "Annie", "Britta")
        return wordList.random()
    }

    fun getTransitiveVerb(): String {
        val wordList: List<String> = listOf(
            "shift",
            "reduce",
            "opt for",
            "pursue",
            "reinforce",
            "convict",
            "generate",
            "copy",
            "communicate with",
            "curl",
            "attain",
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
            "calm",
            "feed",
            "activate",
            "draft",
            "heat",
            "slay",
            "listen to",
            "jump around",
            "belittle",
            "applaud",
            "date",
            "try to kiss",
            "kidnap",
            "eat",
            "dream about"
        )
        return wordList.random()
    }

    fun getVerbSingle(): Pair<String, String> {
        val wordList: List<Pair<String, String>> = listOf(
            Pair("slays ", getAdjective() + " " + getNoun()),
            Pair("dwells on ", getAdjective() + " " + getNoun()),
            Pair("listens to ", getAdjective() + " " + getNoun()),
            Pair("frolics", ""),
            Pair("jumps around ", getNoun()),
            Pair("belittles ", getAdjective() + " " + getNoun()),
            Pair("applauds ", getAdjective() + " " + getNoun()),
            Pair("dates ", getNoun()),
            Pair("runs", ""),
            Pair("moves", ""),
            Pair("leaves", ""),
            Pair("shoves", ""),
            Pair("helps", ""),
            Pair("tries to kiss ", getAdjective() + " " + getNoun()),
            Pair("kidnaps ", getNoun()),
            Pair("eats ", getAdjective() + " " + getNoun()),
            Pair("dreams about ", getNoun())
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

    fun getAdjective(): String {
        val wordList: List<String> = listOf(
            "attractive",
            "bald",
            "beautiful",
            "retarded",
            "gay",
            "inbred",
            "chubby",
            "clean",
            "complex",
            "dazzling",
            "drab",
            "elegant",
            "fancy",
            "fit",
            "sussy",
            "flabby",
            "glamorous",
            "gorgeous",
            "handsome",
            "unlucky",
            "homeless",
            "long",
            "magnificent",
            "muscular",
            "plain",
            "plump",
            "quaint",
            "scruffy",
            "shapely",
            "resourceful",
            "short",
            "skinny",
            "stocky",
            "ugly",
            "unkempt",
            "unsightly",
            "ashy",
            "icy",
            "mango-colored",
            "fish-textured",
            "white",
            "alive",
            "better",
            "careful",
            "clever",
            "dead",
            "easy",
            "famous",
            "gifted",
            "hallowed",
            "helpful",
            "important",
            "inexpensive",
            "mealy",
            "mushy",
            "odd",
            "poor",
            "powerful",
            "rich",
            "shy",
            "tender",
            "unimportant",
            "uninterested",
            "vast",
            "wrong"
        )
        return wordList.random()
    }

}